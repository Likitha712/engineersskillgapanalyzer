package com.skillgap.analyzer.controller;

import com.skillgap.analyzer.model.AnalysisHistory;
import com.skillgap.analyzer.model.GapResult;
import com.skillgap.analyzer.model.Role;
import com.skillgap.analyzer.model.RoleStat;
import com.skillgap.analyzer.repository.AnalysisHistoryRepository;
import com.skillgap.analyzer.repository.RoleRepository;
import com.skillgap.analyzer.service.SkillGapService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
public class SkillGapController {

    private final RoleRepository roleRepository;
    private final SkillGapService skillGapService;
    private final AnalysisHistoryRepository analysisHistoryRepository;

    public SkillGapController(RoleRepository roleRepository,
                               SkillGapService skillGapService,
                               AnalysisHistoryRepository analysisHistoryRepository) {
        this.roleRepository = roleRepository;
        this.skillGapService = skillGapService;
        this.analysisHistoryRepository = analysisHistoryRepository;
    }

    /** Home page: branch dropdown + trending role preview + a peek at this user's recent history. */
    @GetMapping("/")
    public String index(Model model, HttpSession session) {
        model.addAttribute("branches", roleRepository.findAllBranches());
        model.addAttribute("userName", session.getAttribute("userName"));

        // "Most searched role" preview — computed across all users, read-only aggregation.
        RoleStat mostSearched = analysisHistoryRepository.findMostSearchedRole();
        if (mostSearched != null) {
            Role fullRole = roleRepository.findByRoleNameAndBranch(mostSearched.getRoleName(), mostSearched.getBranch());
            if (fullRole != null) {
                mostSearched.setRequiredSkills(fullRole.getRequiredSkills());
            }
        }
        model.addAttribute("trendingRole", mostSearched);

        // Quick peek at this user's own recent activity (full list lives on /history).
        Long userId = (Long) session.getAttribute("userId");
        List<AnalysisHistory> recentHistory = analysisHistoryRepository.findByUserId(userId);
        model.addAttribute("recentHistoryCount", recentHistory.size());
        model.addAttribute("recentHistoryPreview",
                recentHistory.stream().limit(3).collect(Collectors.toList()));

        return "index";
    }

    /** Shows every past analysis this user has run, most recent first. Read-only — nothing here is ever edited. */
    @GetMapping("/history")
    public String history(Model model, HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        List<AnalysisHistory> pastAnalyses = analysisHistoryRepository.findByUserId(userId);
        model.addAttribute("pastAnalyses", pastAnalyses);
        model.addAttribute("userName", session.getAttribute("userName"));
        return "history";
    }

    /**
     * AJAX endpoint called from index.html via fetch() whenever the
     * user changes the branch dropdown. Returns roles as JSON so the
     * role dropdown can be repopulated without a page reload.
     */
    @GetMapping("/api/roles")
    @ResponseBody
    public List<Map<String, Object>> getRolesByBranch(@RequestParam String branch) {
        return roleRepository.findRolesByBranch(branch).stream()
                .map(r -> {
                    Map<String, Object> m = new LinkedHashMap<>();
                    m.put("id", r.getId());
                    m.put("roleName", r.getRoleName());
                    return m;
                })
                .collect(Collectors.toList());
    }

    /** Handles the final form submit: branch + role + student's own skills. */
    @PostMapping("/analyze")
    public String analyze(@RequestParam String branch,
                           @RequestParam String roleName,
                           @RequestParam(required = false) String skills,
                           HttpSession session,
                           Model model) {

        Role role = roleRepository.findByRoleNameAndBranch(roleName, branch);

        if (role == null) {
            model.addAttribute("branches", roleRepository.findAllBranches());
            model.addAttribute("error", "Selected role could not be found. Please try again.");
            return "index";
        }

        // Unchanged: same SkillGapService.analyze() call and logic as before.
        GapResult result = skillGapService.analyze(role, skills);
        model.addAttribute("result", result);
        model.addAttribute("requiredSkills", role.getRequiredSkills());
        model.addAttribute("userName", session.getAttribute("userName"));

        // New: persist this run as a permanent history record for the logged-in user.
        // This only ever INSERTs a new row — it never touches previously saved analyses.
        Long userId = (Long) session.getAttribute("userId");
        AnalysisHistory record = new AnalysisHistory();
        record.setUserId(userId);
        record.setRoleName(result.getRoleName());
        record.setBranch(result.getBranch());
        record.setMatchPercentage(result.getMatchPercentage());
        record.setGapPercentage(result.getGapPercentage());
        record.setMatchedSkills(String.join(", ", result.getMatchedSkills()));
        record.setMissingSkills(String.join(", ", result.getMissingSkills()));
        analysisHistoryRepository.save(record);

        return "result";
    }
}
