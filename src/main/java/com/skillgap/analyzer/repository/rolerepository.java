package com.skillgap.analyzer.repository;

import com.skillgap.analyzer.model.Role;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Pure Spring JDBC repository (no JPA/Hibernate) for the "roles" table.
 */
@Repository
public class RoleRepository {

    private final JdbcTemplate jdbcTemplate;

    private final RowMapper<Role> roleRowMapper = (rs, rowNum) -> new Role(
            rs.getLong("id"),
            rs.getString("role_name"),
            rs.getString("branch"),
            rs.getString("required_skills")
    );

    public RoleRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    /** Distinct list of engineering branches, used to populate the first dropdown. */
    public List<String> findAllBranches() {
        return jdbcTemplate.queryForList(
                "SELECT DISTINCT branch FROM roles ORDER BY branch", String.class);
    }

    /** All roles belonging to a branch, used to populate the second dropdown. */
    public List<Role> findRolesByBranch(String branch) {
        return jdbcTemplate.query(
                "SELECT * FROM roles WHERE branch = ? ORDER BY role_name",
                roleRowMapper, branch);
    }

    /** Fetch one role by name + branch (branch is included since role names are scoped per branch). */
    public Role findByRoleNameAndBranch(String roleName, String branch) {
        List<Role> results = jdbcTemplate.query(
                "SELECT * FROM roles WHERE role_name = ? AND branch = ?",
                roleRowMapper, roleName, branch);
        return results.isEmpty() ? null : results.get(0);
    }
}
