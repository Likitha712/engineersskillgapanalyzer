package com.skillgap.analyzer.model;

/**
 * Represents a single engineering role stored in the "roles" table.
 * requiredSkills is stored as a comma separated string in the DB,
 * e.g. "Java, Spring Boot, Node.js, SQL"
 */
public class Role {

    private Long id;
    private String roleName;
    private String branch;
    private String requiredSkills;

    public Role() {
    }

    public Role(Long id, String roleName, String branch, String requiredSkills) {
        this.id = id;
        this.roleName = roleName;
        this.branch = branch;
        this.requiredSkills = requiredSkills;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public String getRequiredSkills() {
        return requiredSkills;
    }

    public void setRequiredSkills(String requiredSkills) {
        this.requiredSkills = requiredSkills;
    }
}
