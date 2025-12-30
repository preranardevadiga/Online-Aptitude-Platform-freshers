package com.quizportal.repository;

import com.quizportal.model.UserBadge;
import com.quizportal.model.User;
import com.quizportal.model.Badge;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface UserBadgeRepository extends JpaRepository<UserBadge, Long> {
    List<UserBadge> findByUserOrderByEarnedAtDesc(User user);
    List<UserBadge> findByUserId(Long userId);
    Optional<UserBadge> findByUserAndBadge(User user, Badge badge);
    boolean existsByUserAndBadge(User user, Badge badge);
}
