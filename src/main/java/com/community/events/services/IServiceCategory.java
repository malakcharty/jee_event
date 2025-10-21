package com.community.events.services;
import com.community.events.entities.Category;
import java.util.List;
public interface IServiceCategory {
    Category create(Category category);
    Category get(Long id);
    List<Category> all();
    Category update(Category category);
    void delete(Long id);

}
