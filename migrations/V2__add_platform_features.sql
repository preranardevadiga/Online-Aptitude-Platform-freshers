-- Migration V2: Add Platform Features (Categories, Badges, Leaderboard, Enhanced Tracking)
-- This extends the existing schema WITHOUT breaking current functionality

-- 1. Add Categories table
CREATE TABLE IF NOT EXISTS categories (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    description TEXT,
    icon VARCHAR(50),
    display_order INT DEFAULT 0,
    active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 2. Add category_id to tests table (extend existing table)
ALTER TABLE tests 
ADD COLUMN IF NOT EXISTS category_id BIGINT,
ADD COLUMN IF NOT EXISTS test_mode VARCHAR(20) DEFAULT 'TEST' COMMENT 'PRACTICE or TEST',
ADD COLUMN IF NOT EXISTS total_time_minutes INT DEFAULT 0 COMMENT 'Total test duration in minutes',
ADD CONSTRAINT fk_test_category FOREIGN KEY (category_id) REFERENCES categories(id);

-- 3. Add category_id to questions table (for standalone practice questions)
ALTER TABLE questions 
ADD COLUMN IF NOT EXISTS category_id BIGINT,
ADD COLUMN IF NOT EXISTS difficulty VARCHAR(20) DEFAULT 'MEDIUM' COMMENT 'EASY, MEDIUM, HARD',
ADD CONSTRAINT fk_question_category FOREIGN KEY (category_id) REFERENCES categories(id);

-- 4. Enhance results table with additional tracking fields
ALTER TABLE results 
ADD COLUMN IF NOT EXISTS time_taken_seconds INT DEFAULT 0,
ADD COLUMN IF NOT EXISTS attempt_number INT DEFAULT 1,
ADD COLUMN IF NOT EXISTS score DECIMAL(10,2) DEFAULT 0.00,
ADD COLUMN IF NOT EXISTS accuracy DECIMAL(5,2) DEFAULT 0.00,
ADD COLUMN IF NOT EXISTS completed BOOLEAN DEFAULT TRUE,
ADD COLUMN IF NOT EXISTS auto_submitted BOOLEAN DEFAULT FALSE;

-- 5. Create badges table
CREATE TABLE IF NOT EXISTS badges (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    description TEXT,
    icon VARCHAR(50),
    criteria_type VARCHAR(50) NOT NULL COMMENT 'TESTS_COMPLETED, HIGH_SCORE, STREAK, etc',
    criteria_value INT NOT NULL,
    points INT DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 6. Create user_badges junction table
CREATE TABLE IF NOT EXISTS user_badges (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    badge_id BIGINT NOT NULL,
    earned_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (badge_id) REFERENCES badges(id) ON DELETE CASCADE,
    UNIQUE KEY unique_user_badge (user_id, badge_id)
);

-- 7. Create leaderboard table (materialized view approach)
CREATE TABLE IF NOT EXISTS leaderboard (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    total_points INT DEFAULT 0,
    total_tests_completed INT DEFAULT 0,
    highest_score DECIMAL(10,2) DEFAULT 0.00,
    average_score DECIMAL(10,2) DEFAULT 0.00,
    total_correct_answers INT DEFAULT 0,
    total_questions_attempted INT DEFAULT 0,
    current_streak INT DEFAULT 0,
    last_updated TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    UNIQUE KEY unique_user_leaderboard (user_id)
);

-- 8. Create test_attempts table for detailed tracking
CREATE TABLE IF NOT EXISTS test_attempts (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    test_id BIGINT NOT NULL,
    result_id BIGINT,
    attempt_number INT DEFAULT 1,
    started_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    completed_at TIMESTAMP NULL,
    time_taken_seconds INT DEFAULT 0,
    score DECIMAL(10,2) DEFAULT 0.00,
    total_questions INT DEFAULT 0,
    correct_answers INT DEFAULT 0,
    percentage DECIMAL(5,2) DEFAULT 0.00,
    status VARCHAR(20) DEFAULT 'IN_PROGRESS' COMMENT 'IN_PROGRESS, COMPLETED, ABANDONED',
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (test_id) REFERENCES tests(id) ON DELETE CASCADE,
    FOREIGN KEY (result_id) REFERENCES results(id) ON DELETE SET NULL
);

-- 9. Add indexes for performance
CREATE INDEX idx_tests_category ON tests(category_id);
CREATE INDEX idx_tests_active ON tests(active);
CREATE INDEX idx_questions_category ON questions(category_id);
CREATE INDEX idx_results_user ON results(user_id);
CREATE INDEX idx_results_test ON results(test_id);
CREATE INDEX idx_results_submitted ON results(submitted_at);
CREATE INDEX idx_user_badges_user ON user_badges(user_id);
CREATE INDEX idx_test_attempts_user ON test_attempts(user_id);
CREATE INDEX idx_test_attempts_status ON test_attempts(status);
CREATE INDEX idx_leaderboard_points ON leaderboard(total_points DESC);

-- 10. Insert default categories
INSERT INTO categories (name, description, icon, display_order) VALUES
('Quantitative Aptitude', 'Test your mathematical and numerical ability', '🔢', 1),
('Verbal Ability', 'Enhance your language and communication skills', '📝', 2),
('Data Interpretation', 'Analyze and interpret data from charts and tables', '📊', 3),
('Puzzles', 'Solve logical puzzles and brain teasers', '🧩', 4),
('Number Series', 'Identify patterns in number sequences', '🔢', 5);

-- 11. Insert default badges
INSERT INTO badges (name, description, icon, criteria_type, criteria_value, points) VALUES
('Beginner Badge', 'Completed 5 quizzes', '🥉', 'TESTS_COMPLETED', 5, 50),
('Intermediate Badge', 'Completed 25 quizzes', '🥈', 'TESTS_COMPLETED', 25, 250),
('Pro Badge', 'Scored above 90% in 10 tests', '🥇', 'HIGH_SCORE_COUNT', 10, 500),
('Perfect Score', 'Achieved 100% in any test', '💯', 'PERFECT_SCORE', 1, 100),
('Speed Demon', 'Completed 10 tests in record time', '⚡', 'FAST_COMPLETION', 10, 200),
('Consistent Performer', 'Maintained 80%+ average over 20 tests', '🎯', 'CONSISTENT_HIGH', 20, 300);

COMMIT;
