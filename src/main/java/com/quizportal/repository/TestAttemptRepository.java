package com.quizportal.repository;

import com.quizportal.model.TestAttempt;
import com.quizportal.model.User;
import com.quizportal.model.Test;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TestAttemptRepository extends JpaRepository<TestAttempt, Long> {
    List<TestAttempt> findByUserOrderByStartedAtDesc(User user);
    List<TestAttempt> findByUserIdOrderByStartedAtDesc(Long userId);
    List<TestAttempt> findByUserAndTestOrderByAttemptNumberDesc(User user, Test test);
    List<TestAttempt> findByUserAndStatusOrderByCompletedAtDesc(User user, String status);
    List<TestAttempt> findTop10ByUserAndStatusOrderByCompletedAtDesc(User user, String status);
    List<TestAttempt> findByUser_Username(String username);
    
    @Query("SELECT COUNT(ta) FROM TestAttempt ta WHERE ta.user = :user AND ta.status = 'COMPLETED'")
    Long countCompletedByUser(@Param("user") User user);
    
    @Query("SELECT COUNT(ta) FROM TestAttempt ta WHERE ta.user = :user AND ta.percentage >= :minPercentage AND ta.status = 'COMPLETED'")
    Long countHighScoresByUser(@Param("user") User user, @Param("minPercentage") Double minPercentage);
    
    @Query("SELECT ta FROM TestAttempt ta WHERE ta.user.id = :userId AND ta.startedAt >= :startDate ORDER BY ta.startedAt DESC")
    List<TestAttempt> findByUserIdAndDateRange(@Param("userId") Long userId, @Param("startDate") LocalDateTime startDate);
}
