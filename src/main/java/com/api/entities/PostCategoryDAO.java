package com.api.entities;

public class PostCategoryDAO {

    private String name;
    private String description;
    private String status;

    // Default constructor
    public PostCategoryDAO() {
    }

    // Constructor with parameters
    public PostCategoryDAO(String name, String description) {
        this.name = name;
        this.description = description;
    }

    // Getters and Setters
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
    public String getstatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
