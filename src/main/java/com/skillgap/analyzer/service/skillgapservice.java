package com.skillgap.analyzer.service;

import com.skillgap.analyzer.model.GapResult;
import com.skillgap.analyzer.model.Role;
import com.skillgap.analyzer.model.SkillCourse;
import org.springframework.stereotype.Service;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Compares the student's entered skills against a role's required skills
 * and builds a GapResult, including auto-generated study links for
 * every missing skill.
 */
@Service
public class SkillGapService {

    public GapResult analyze(Role role, String studentSkillsRaw) {

        List<String> requiredSkills = splitSkills(role.getRequiredSkills());

        Set<String> studentSkillsLower = Arrays.stream(
                        studentSkillsRaw == null ? new String[0] : studentSkillsRaw.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .map(String::toLowerCase)
                .collect(Collectors.toSet());

        List<String> matched = new ArrayList<>();
        List<String> missing = new ArrayList<>();

        for (String skill : requiredSkills) {
            if (studentSkillsLower.contains(skill.toLowerCase())) {
                matched.add(skill);
            } else {
                missing.add(skill);
            }
        }

        double matchPct = requiredSkills.isEmpty()
                ? 0
                : (matched.size() * 100.0 / requiredSkills.size());
        double gapPct = 100.0 - matchPct;

        List<SkillCourse> courseSuggestions = missing.stream()
                .map(this::buildCourseLinks)
                .collect(Collectors.toList());

        GapResult result = new GapResult();
        result.setRoleName(role.getRoleName());
        result.setBranch(role.getBranch());
        result.setMatchedSkills(matched);
        result.setMissingSkills(missing);
        result.setMatchPercentage(round(matchPct));
        result.setGapPercentage(round(gapPct));
        result.setCourseSuggestions(courseSuggestions);

        return result;
    }

    private List<String> splitSkills(String csv) {
        return Arrays.stream(csv.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toList());
    }

    /**
     * Builds ready-to-click search links for a missing skill.
     * These are generic search URLs (no hardcoded course catalogue needed),
     * so every one of the 90+ skills in the dataset is covered automatically.
     */
    private SkillCourse buildCourseLinks(String skill) {
        String q = URLEncoder.encode(skill + " tutorial for beginners", StandardCharsets.UTF_8);
        String qPlain = URLEncoder.encode(skill, StandardCharsets.UTF_8);

        String youtube = "https://www.youtube.com/results?search_query=" + q;
        String coursera = "https://www.coursera.org/search?query=" + qPlain;
        String w3 = "https://www.google.com/search?q=" + qPlain + "+free+course+site:w3schools.com+OR+site:freecodecamp.org";

        return new SkillCourse(skill, youtube, coursera, w3);
    }

    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
