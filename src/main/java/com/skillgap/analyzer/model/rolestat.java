package com.skillgap.analyzer.model;

/**
 * A role paired with how many times it has been analyzed across
 * all users — used to power the "Most Searched Role" preview.
 */
public class RoleStat {

    private String roleName;
    private String branch;
    private String requiredSkills;
    private long searchCount;

    public RoleStat() {
    }

    public RoleStat(String roleName, String branch, long searchCount) {
        this.roleName = roleName;
        this.branch = branch;
        this.searchCount = searchCount;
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

    public long getSearchCount() {
        return searchCount;
    }

    public void setSearchCount(long searchCount) {
        this.searchCount = searchCount;
    }
}
