// Name: Huang Chenhang
// Student ID: s1580550

package com.mpoly.wiki.form;

/**
 * Backing object for the "create / edit article" form. categoryId is the id of
 * the category chosen in the drop down.
 */
public class ArticleForm {

    private String title;
    private String body;
    private Long categoryId;

    public ArticleForm() {
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }
}
