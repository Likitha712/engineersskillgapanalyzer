package com.skillgap.analyzer.model;

/**
 * Holds study-material links generated for a single missing skill.
 */
public class SkillCourse {

    private String skill;
    private String youtubeLink;
    private String courseraLink;
    private String w3schoolsLink;

    public SkillCourse() {
    }

    public SkillCourse(String skill, String youtubeLink, String courseraLink, String w3schoolsLink) {
        this.skill = skill;
        this.youtubeLink = youtubeLink;
        this.courseraLink = courseraLink;
        this.w3schoolsLink = w3schoolsLink;
    }

    public String getSkill() {
        return skill;
    }

    public void setSkill(String skill) {
        this.skill = skill;
    }

    public String getYoutubeLink() {
        return youtubeLink;
    }

    public void setYoutubeLink(String youtubeLink) {
        this.youtubeLink = youtubeLink;
    }

    public String getCourseraLink() {
        return courseraLink;
    }

    public void setCourseraLink(String courseraLink) {
        this.courseraLink = courseraLink;
    }

    public String getW3schoolsLink() {
        return w3schoolsLink;
    }

    public void setW3schoolsLink(String w3schoolsLink) {
        this.w3schoolsLink = w3schoolsLink;
    }
}
