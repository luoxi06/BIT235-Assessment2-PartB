// Name: Huang Chenhang
// Student ID: s1580550

package com.mpoly.wiki.repository;

import com.mpoly.wiki.model.Category;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Categories kept in a HashMap, with three starter categories created when the
 * application starts. The Map is used like a small table with id as primary key.
 */
@Repository
public class InMemoryCategoryRepository implements CategoryRepository {

    private final Map<Long, Category> byId = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(0);

    public InMemoryCategoryRepository() {
        save(new Category(null, "History", "Events, people and ideas from the past."));
        save(new Category(null, "Biology", "Living things and the natural world."));
        save(new Category(null, "Computing", "Computers, software and programming."));
    }

    @Override
    public List<Category> findAll() {
        List<Category> all = new ArrayList<>(byId.values());
        all.sort(Comparator.comparing(Category::getName, String.CASE_INSENSITIVE_ORDER));
        return all;
    }

    @Override
    public Optional<Category> findById(Long id) {
        if (id == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(byId.get(id));
    }

    @Override
    public Optional<Category> findByName(String name) {
        if (name == null) {
            return Optional.empty();
        }
        return byId.values().stream()
                .filter(c -> c.getName().equalsIgnoreCase(name.trim()))
                .findFirst();
    }

    @Override
    public synchronized Category save(Category category) {
        if (category.getId() == null) {
            category.setId(nextId.incrementAndGet());
        }
        byId.put(category.getId(), category);
        return category;
    }
}
