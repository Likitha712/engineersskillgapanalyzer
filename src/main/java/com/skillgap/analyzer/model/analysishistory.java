package com.skillgap.analyzer.model;

import java.time.LocalDateTime;

/**
 * A single saved skill-gap analysis for a logged-in user.
 * Written once per /analyze submission; never modified afterwards,
 * so a user's past reports always stay exactly as they were run.
 */
public class AnalysisHistory {

    private Long id;
    private Long userId;
    private String roleName;
    private String branch;
    private double matchPercentage;
    private double gapPercentage;
    private String matchedSkills;   // stored as comma separated text
    private String missingSkills;   // stored as comma separated text
    private LocalDateTime analyzedAt;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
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

    public String getMatchedSkills() {
        return matchedSkills;
    }

    public void setMatchedSkills(String matchedSkills) {
        this.matchedSkills = matchedSkills;
    }

    public String getMissingSkills() {
        return missingSkills;
    }

    public void setMissingSkills(String missingSkills) {
        this.missingSkills = missingSkills;
    }

    public LocalDateTime getAnalyzedAt() {
        return analyzedAt;
    }

    public void setAnalyzedAt(LocalDateTime analyzedAt) {
        this.analyzedAt = analyzedAt;
    }
}
