package com.skillgap.analyzer.repository;

import com.skillgap.analyzer.model.AnalysisHistory;
import com.skillgap.analyzer.model.RoleStat;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Every call to save() INSERTs a brand new row. There is deliberately
 * no update()/delete() here — past analyses are immutable history,
 * so a user's earlier reports are never altered by later ones.
 */
@Repository
public class AnalysisHistoryRepository {

    private final JdbcTemplate jdbcTemplate;

    private final RowMapper<AnalysisHistory> rowMapper = (rs, rowNum) -> {
        AnalysisHistory h = new AnalysisHistory();
        h.setId(rs.getLong("id"));
        h.setUserId(rs.getLong("user_id"));
        h.setRoleName(rs.getString("role_name"));
        h.setBranch(rs.getString("branch"));
        h.setMatchPercentage(rs.getDouble("match_percentage"));
        h.setGapPercentage(rs.getDouble("gap_percentage"));
        h.setMatchedSkills(rs.getString("matched_skills"));
        h.setMissingSkills(rs.getString("missing_skills"));
        h.setAnalyzedAt(rs.getTimestamp("analyzed_at").toLocalDateTime());
        return h;
    };

    public AnalysisHistoryRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void save(AnalysisHistory history) {
        jdbcTemplate.update(
                "INSERT INTO analysis_history " +
                        "(user_id, role_name, branch, match_percentage, gap_percentage, matched_skills, missing_skills) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?)",
                history.getUserId(),
                history.getRoleName(),
                history.getBranch(),
                history.getMatchPercentage(),
                history.getGapPercentage(),
                history.getMatchedSkills(),
                history.getMissingSkills()
        );
    }

    public List<AnalysisHistory> findByUserId(Long userId) {
        return jdbcTemplate.query(
                "SELECT * FROM analysis_history WHERE user_id = ? ORDER BY analyzed_at DESC",
                rowMapper, userId);
    }

    /**
     * The single most-analyzed role across ALL users (a simple GROUP BY / COUNT).
     * Read-only — does not touch or aggregate any user's individual history rows,
     * it only counts them. Returns null if no analyses have been run yet.
     */
    public RoleStat findMostSearchedRole() {
        List<RoleStat> top = jdbcTemplate.query(
                "SELECT role_name, branch, COUNT(*) AS search_count " +
                        "FROM analysis_history " +
                        "GROUP BY role_name, branch " +
                        "ORDER BY search_count DESC, MAX(analyzed_at) DESC " +
                        "LIMIT 1",
                (rs, rowNum) -> new RoleStat(
                        rs.getString("role_name"),
                        rs.getString("branch"),
                        rs.getLong("search_count"))
        );
        return top.isEmpty() ? null : top.get(0);
    }

    /** Top N most-analyzed roles across all users, for a "Trending Roles" list. */
    public List<RoleStat> findTopSearchedRoles(int limit) {
        return jdbcTemplate.query(
                "SELECT role_name, branch, COUNT(*) AS search_count " +
                        "FROM analysis_history " +
                        "GROUP BY role_name, branch " +
                        "ORDER BY search_count DESC, MAX(analyzed_at) DESC " +
                        "LIMIT ?",
                (rs, rowNum) -> new RoleStat(
                        rs.getString("role_name"),
                        rs.getString("branch"),
                        rs.getLong("search_count")),
                limit
        );
    }
}
