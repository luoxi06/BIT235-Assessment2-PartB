// Name: Huang Chenhang
// Student ID: s1580550

package com.mpoly.wiki.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/**
 * One wiki article. It belongs to exactly one Category and keeps the date it
 * was first created (updates do not change that date).
 */
public class Article {

    // How many characters a preview on the home page shows.
    public static final int PREVIEW_LENGTH = 140;

    private static final DateTimeFormatter DISPLAY_DATE =
            DateTimeFormatter.ofPattern("d MMMM uuuu", Locale.ENGLISH);

    private Long id;
    private String title;
    private String body;
    private LocalDate created;
    private Category category;

    public Article() {
    }

    public Article(Long id, String title, String body, LocalDate created, Category category) {
        this.id = id;
        this.title = title;
        this.body = body;
        this.created = created;
        this.category = category;
    }

    /**
     * The date as it is printed on the article page, for example "20 March 2023".
     */
    public String getCreatedText() {
        return created == null ? "" : DISPLAY_DATE.format(created);
    }

    /**
     * A short preview of the article text for the home and category pages:
     * at most PREVIEW_LENGTH characters, ending with "..." when it was cut.
     */
    public String getPreview() {
        String flat = body == null ? "" : body.replaceAll("\\s+", " ").trim();
        if (flat.length() <= PREVIEW_LENGTH) {
            return flat;
        }
        // Cut at a space so a word is not split in half.
        int cut = flat.lastIndexOf(' ', PREVIEW_LENGTH);
        if (cut < PREVIEW_LENGTH / 2) {
            cut = PREVIEW_LENGTH;
        }
        return flat.substring(0, cut).trim() + "...";
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public LocalDate getCreated() {
        return created;
    }

    public void setCreated(LocalDate created) {
        this.created = created;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }
}
