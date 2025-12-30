package com.quizportal.repository;

import com.quizportal.model.Category;
import com.quizportal.model.Test;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TestRepository extends JpaRepository<Test, Long> {
    List<Test> findByActiveTrue();
    List<Test> findByCategoryAndActiveOrderByCreatedAtDesc(Category category, Boolean active);
    int countByCategoryAndActive(Category category, Boolean active);
}
