package com.quizportal.repository;

import com.quizportal.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Long> {
    List<Question> findByTestId(Long testId);
    List<Question> findByCategoryName(String categoryName);
    
    @Query("SELECT COUNT(q) FROM Question q WHERE q.test.category.id = :categoryId")
    int countByCategoryId(@Param("categoryId") Long categoryId);
}
