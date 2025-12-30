package com.quizportal.repository;

import com.quizportal.model.Leaderboard;
import com.quizportal.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface LeaderboardRepository extends JpaRepository<Leaderboard, Long> {
    Optional<Leaderboard> findByUser(User user);
    Optional<Leaderboard> findByUserId(Long userId);
    List<Leaderboard> findAllByOrderByTotalPointsDesc();
    
    @Query("SELECT l FROM Leaderboard l ORDER BY l.totalPoints DESC")
    List<Leaderboard> findTopByPoints();
}
