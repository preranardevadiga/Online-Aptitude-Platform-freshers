package com.quizportal.repository;

import com.quizportal.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    List<Category> findByActiveOrderByDisplayOrderAsc(Boolean active);
    Optional<Category> findByName(String name);
    List<Category> findAllByOrderByDisplayOrderAsc();
}
