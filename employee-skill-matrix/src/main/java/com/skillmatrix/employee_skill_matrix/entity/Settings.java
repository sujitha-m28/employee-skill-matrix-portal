package com.skillmatrix.employee_skill_matrix.entity;


import jakarta.persistence.*;

@Entity
@Table(name = "settings")
public class Settings {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String organizationName;
    private String timeZone;
    private String theme;

    private boolean aiRecommendations;
    private boolean skillGapAlerts;
    private boolean autoAssignLearningPaths;
    private boolean slackNotifications;

    public Settings() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOrganizationName() {
        return organizationName;
    }

    public void setOrganizationName(String organizationName) {
        this.organizationName = organizationName;
    }

    public String getTimeZone() {
        return timeZone;
    }

    public void setTimeZone(String timeZone) {
        this.timeZone = timeZone;
    }

    public String getTheme() {
        return theme;
    }

    public void setTheme(String theme) {
        this.theme = theme;
    }

    public boolean isAiRecommendations() {
        return aiRecommendations;
    }

    public void setAiRecommendations(boolean aiRecommendations) {
        this.aiRecommendations = aiRecommendations;
    }

    public boolean isSkillGapAlerts() {
        return skillGapAlerts;
    }

    public void setSkillGapAlerts(boolean skillGapAlerts) {
        this.skillGapAlerts = skillGapAlerts;
    }

    public boolean isAutoAssignLearningPaths() {
        return autoAssignLearningPaths;
    }

    public void setAutoAssignLearningPaths(boolean autoAssignLearningPaths) {
        this.autoAssignLearningPaths = autoAssignLearningPaths;
    }

    public boolean isSlackNotifications() {
        return slackNotifications;
    }

    public void setSlackNotifications(boolean slackNotifications) {
        this.slackNotifications = slackNotifications;
    }
}
