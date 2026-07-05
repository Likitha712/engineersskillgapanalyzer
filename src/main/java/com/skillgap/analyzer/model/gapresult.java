package com.skillgap.analyzer.model;

import java.util.List;

/**
 * The computed result of comparing a student's skills against
 * a chosen role's required skills.
 */
public class GapResult {

    private String roleName;
    private String branch;
    private List<String> matchedSkills;
    private List<String> missingSkills;
    private double matchPercentage;
    private double gapPercentage;
    private List<SkillCourse> courseSuggestions;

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

    public List<String> getMatchedSkills() {
        return matchedSkills;
    }

    public void setMatchedSkills(List<String> matchedSkills) {
        this.matchedSkills = matchedSkills;
    }

    public List<String> getMissingSkills() {
        return missingSkills;
    }

    public void setMissingSkills(List<String> missingSkills) {
        this.missingSkills = missingSkills;
    }

    public double getMatchPercentage() {
        return matchPercentage;
    }

    public void setMatchPercentage(double matchPercentage) {
        this.matchPercentage = matchPercentage;
    }

    public double getGapPercentage() {
        return gapPercentage;
    }

    public void setGapPercentage(double gapPercentage) {
        this.gapPercentage = gapPercentage;
    }

    public List<SkillCourse> getCourseSuggestions() {
        return courseSuggestions;
    }

    public void setCourseSuggestions(List<SkillCourse> courseSuggestions) {
        this.courseSuggestions = courseSuggestions;
    }
}
