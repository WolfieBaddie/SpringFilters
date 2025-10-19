package com.t2404e.springfilters.repository;
import com.t2404e.springfilters.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
public interface CategoryRepository extends JpaRepository<Category, Long> {
}