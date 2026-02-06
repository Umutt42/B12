package com.b12.web.dto;

import java.util.List;

public class ThemeDtos {

    private Long id;
    private String name;
    private String description;
    private boolean archived;

    // Optionnel : pour les réponses API (GET)
    private List<SubThemeDtos> subThemes;

    public ThemeDtos() {
    }

    // getters & setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isArchived() {
        return archived;
    }

    public void setArchived(boolean archived) {
        this.archived = archived;
    }

    public List<SubThemeDtos> getSubThemes() {
        return subThemes;
    }

    public void setSubThemes(List<SubThemeDtos> subThemes) {
        this.subThemes = subThemes;
    }
}
