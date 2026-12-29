// Name: Huang Chenhang
// Student ID: s1580550

package com.mpoly.wiki.model;

/**
 * A category that articles can belong to. One category contains many articles,
 * and each article belongs to exactly one category.
 */
public class Category {

    private Long id;
    private String name;
    private String description;

    public Category() {
    }

    public Category(Long id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }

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
}
