// Name: Huang Chenhang
// Student ID: s1580550

package com.mpoly.wiki.repository;

import com.mpoly.wiki.model.Article;
import com.mpoly.wiki.model.Category;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Articles kept in a HashMap, keyed by id. A few starter articles are created
 * here so the home, article and category pages have something to show.
 */
@Repository
public class InMemoryArticleRepository implements ArticleRepository {

    private final Map<Long, Article> byId = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(0);

    /**
     * The CategoryRepository is passed in so each starter article can be linked
     * to its category object (the "one category has many articles" relationship).
     */
    public InMemoryArticleRepository(CategoryRepository categories) {
        LocalDate today = LocalDate.now();

        Category history = categories.findByName("History").orElseThrow();
        Category biology = categories.findByName("Biology").orElseThrow();
        Category computing = categories.findByName("Computing").orElseThrow();

        save(new Article(null, "Object-oriented programming",
                "Object-oriented programming (OOP) is a programming paradigm based on the concept of objects, "
                        + "which can contain data and code. In OOP, computer programs are designed by making "
                        + "them out of objects that interact with one another. Many of the most widely used "
                        + "programming languages are multi-paradigm and support object-oriented programming "
                        + "to a greater or lesser degree.",
                today.minusDays(1), computing));

        save(new Article(null, "American Revolution",
                "The American Revolution was an ideological and political revolution that occurred in British "
                        + "America between 1765 and 1791. The Americans in the Thirteen Colonies formed "
                        + "independent states that defeated the British in the American Revolutionary War "
                        + "(1775-1783), gaining independence from the British Crown and establishing the "
                        + "United States as the first nation-state founded on Enlightenment principles of "
                        + "liberal democracy.",
                today.minusDays(2), history));

        save(new Article(null, "Ants",
                "Ants are eusocial insects of the family Formicidae and, along with the related wasps and "
                        + "bees, belong to the order Hymenoptera. Ants evolved from vespoid wasp ancestors in "
                        + "the Cretaceous period and diversified after the rise of flowering plants. More than "
                        + "13,800 of an estimated total of 22,000 species have been classified.",
                today.minusDays(4), biology));

        save(new Article(null, "Java (programming language)",
                "Java is a high-level, class-based, object-oriented programming language that is designed to "
                        + "have as few implementation dependencies as possible. It is a general-purpose "
                        + "programming language intended to let programmers write once, run anywhere, meaning "
                        + "that compiled Java code can run on all platforms that support Java without the need "
                        + "to recompile.",
                today.minusDays(6), computing));

        save(new Article(null, "Ancient Egypt",
                "Ancient Egypt was a civilisation of ancient Northeast Africa, situated in the lower reaches "
                        + "of the Nile River. It was concentrated along the middle to lower reaches of the Nile "
                        + "River, reaching its greatest extension during the second millennium BC, which is "
                        + "referred to as the New Kingdom period.",
                today.minusDays(9), history));

        save(new Article(null, "Photosynthesis",
                "Photosynthesis is a biological process used by many cellular organisms to convert light "
                        + "energy into chemical energy, which is stored in organic compounds that can later "
                        + "be released to fuel the organism's metabolic activities. Most plants, algae and "
                        + "cyanobacteria perform photosynthesis; such organisms are called photoautotrophs.",
                today.minusDays(12), biology));
    }

    // Newest first, then by id so the order is stable.
    private static final Comparator<Article> NEWEST_FIRST = Comparator
            .comparing(Article::getCreated, Comparator.reverseOrder())
            .thenComparing(Article::getId, Comparator.reverseOrder());

    @Override
    public List<Article> findAll() {
        List<Article> all = new ArrayList<>(byId.values());
        all.sort(NEWEST_FIRST);
        return all;
    }

    @Override
    public Optional<Article> findById(Long id) {
        if (id == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(byId.get(id));
    }

    @Override
    public List<Article> findByCategoryId(Long categoryId) {
        List<Article> result = new ArrayList<>();
        if (categoryId == null) {
            return result;
        }
        for (Article article : byId.values()) {
            if (article.getCategory() != null && categoryId.equals(article.getCategory().getId())) {
                result.add(article);
            }
        }
        result.sort(NEWEST_FIRST);
        return result;
    }

    @Override
    public synchronized Article save(Article article) {
        if (article.getId() == null) {
            // New article: give it the next id, like an auto-increment column.
            article.setId(nextId.incrementAndGet());
        }
        byId.put(article.getId(), article);
        return article;
    }

    @Override
    public synchronized void deleteById(Long id) {
        if (id != null) {
            byId.remove(id);
        }
    }

    @Override
    public long count() {
        return byId.size();
    }
}
