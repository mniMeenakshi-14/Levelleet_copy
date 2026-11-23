package com.levelleet.levelleet_backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "levels")
public class Level {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "level_id")
    private Integer id;

    @Column(name = "language_id", nullable = false)
    private Integer languageId;

    @Column(name = "level_name", nullable = false, length = 30)
    private String levelName;

    @Column(name = "level_order", nullable = false)
    private Integer levelOrder;

    @Column(name = "description", length = 500)
    private String description;

    public Level() {
    }

    public Integer getId() {
        return id;
    }

    public Integer getLanguageId() {
        return languageId;
    }

    public void setLanguageId(Integer languageId) {
        this.languageId = languageId;
    }

    public String getLevelName() {
        return levelName;
    }

    public void setLevelName(String levelName) {
        this.levelName = levelName;
    }

    public Integer getLevelOrder() {
        return levelOrder;
    }

    public void setLevelOrder(Integer levelOrder) {
        this.levelOrder = levelOrder;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
