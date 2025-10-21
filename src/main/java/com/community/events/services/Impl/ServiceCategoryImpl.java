package com.community.events.services.Impl;

import com.community.events.entities.Category;
import com.community.events.repositories.CategoryRepository;
import com.community.events.services.IServiceCategory;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class ServiceCategoryImpl implements IServiceCategory {

    private final CategoryRepository repo;

    public ServiceCategoryImpl(CategoryRepository repo) { this.repo = repo; }

    @Override
    public Category create(Category c) { return repo.save(c); }

    @Override @Transactional(readOnly = true)
    public Category get(Long id) {
        return repo.findById(id).orElseThrow(() -> new EntityNotFoundException("Category not found: " + id));
    }

    @Override @Transactional(readOnly = true)
    public List<Category> all() { return repo.findAll(); }

    @Override
    public Category update(Category c) {
        Category x = get(c.getId());
        x.setName(c.getName());
        x.setDescription(c.getDescription());
        return repo.save(x);
    }

    @Override
    public void delete(Long id) {
        if (!repo.existsById(id)) throw new EntityNotFoundException("Category not found: " + id);
        repo.deleteById(id);
    }
}
