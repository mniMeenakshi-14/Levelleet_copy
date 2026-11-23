package com.levelleet.levelleet_backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "topics")
public class Topic {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "topic_id")
    private Long id;

    @Column(name = "level_id", nullable = false)
    private Integer levelId;

    @Column(name = "topic_title", nullable = false, length = 100)
    private String topicTitle;

    @Column(name = "topic_slug", nullable = false, length = 150)
    private String topicSlug;

    @Column(name = "description")
    private String description;

    @Column(name = "topic_order", nullable = false)
    private Integer topicOrder;

    @Column(name = "is_published", nullable = false)
    private Boolean isPublished;

    public Topic() {
    }

    public Long getId() {
        return id;
    }

    public Integer getLevelId() {
        return levelId;
    }

    public void setLevelId(Integer levelId) {
        this.levelId = levelId;
    }

    public String getTopicTitle() {
        return topicTitle;
    }

    public void setTopicTitle(String topicTitle) {
        this.topicTitle = topicTitle;
    }

    public String getTopicSlug() {
        return topicSlug;
    }

    public void setTopicSlug(String topicSlug) {
        this.topicSlug = topicSlug;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getTopicOrder() {
        return topicOrder;
    }

    public void setTopicOrder(Integer topicOrder) {
        this.topicOrder = topicOrder;
    }

    public Boolean getIsPublished() {
        return isPublished;
    }

    public void setIsPublished(Boolean isPublished) {
        this.isPublished = isPublished;
    }
}
