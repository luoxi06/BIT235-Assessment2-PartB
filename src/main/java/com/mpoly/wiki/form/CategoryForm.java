// Name: Huang Chenhang
// Student ID: s1580550

package com.mpoly.wiki.form;

/**
 * Backing object for the "create category" form.
 */
public class CategoryForm {

    private String name;
    private String description;

    public CategoryForm() {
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
