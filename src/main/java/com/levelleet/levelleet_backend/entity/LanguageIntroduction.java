package com.levelleet.levelleet_backend.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "language_introductions")
public class LanguageIntroduction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "introduction_id")
    private Long introductionId;

    @Column(name = "language_id", nullable = false)
    private Integer languageId;

    @Column(name = "introduction", columnDefinition = "TEXT")
    private String introduction;

    @Column(name = "history", columnDefinition = "TEXT")
    private String history;

    @Column(name = "purpose", columnDefinition = "TEXT")
    private String purpose;

    @Column(name = "features", columnDefinition = "TEXT")
    private String features;

    @Column(name = "advantages", columnDefinition = "TEXT")
    private String advantages;

    @Column(name = "limitations", columnDefinition = "TEXT")
    private String limitations;

    @Column(name = "applications", columnDefinition = "TEXT")
    private String applications;

    @Column(name = "real_world_examples", columnDefinition = "TEXT")
    private String realWorldExamples;

    @Column(name = "beginner_guidance", columnDefinition = "TEXT")
    private String beginnerGuidance;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public LanguageIntroduction() {
    }

    public Long getIntroductionId() {
        return introductionId;
    }

    public Integer getLanguageId() {
        return languageId;
    }

    public void setLanguageId(Integer languageId) {
        this.languageId = languageId;
    }

    public String getIntroduction() {
        return introduction;
    }

    public void setIntroduction(String introduction) {
        this.introduction = introduction;
    }

    public String getHistory() {
        return history;
    }

    public void setHistory(String history) {
        this.history = history;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public String getFeatures() {
        return features;
    }

    public void setFeatures(String features) {
        this.features = features;
    }

    public String getAdvantages() {
        return advantages;
    }

    public void setAdvantages(String advantages) {
        this.advantages = advantages;
    }

    public String getLimitations() {
        return limitations;
    }

    public void setLimitations(String limitations) {
        this.limitations = limitations;
    }

    public String getApplications() {
        return applications;
    }

    public void setApplications(String applications) {
        this.applications = applications;
    }

    public String getRealWorldExamples() {
        return realWorldExamples;
    }

    public void setRealWorldExamples(String realWorldExamples) {
        this.realWorldExamples = realWorldExamples;
    }

    public String getBeginnerGuidance() {
        return beginnerGuidance;
    }

    public void setBeginnerGuidance(String beginnerGuidance) {
        this.beginnerGuidance = beginnerGuidance;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
