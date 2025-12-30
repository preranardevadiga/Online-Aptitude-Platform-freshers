-- Seed Data: Sample Questions for Each Category
-- Run this after V2 migration to populate sample questions

-- Get category IDs (assuming they were just created)
SET @quant_id = (SELECT id FROM categories WHERE name = 'Quantitative Aptitude');
SET @verbal_id = (SELECT id FROM categories WHERE name = 'Verbal Ability');
SET @data_id = (SELECT id FROM categories WHERE name = 'Data Interpretation');
SET @puzzle_id = (SELECT id FROM categories WHERE name = 'Puzzles');
SET @series_id = (SELECT id FROM categories WHERE name = 'Number Series');

-- Quantitative Aptitude Questions
INSERT INTO questions (question_text, option_a, option_b, option_c, option_d, correct_option, category_id, difficulty, test_id) VALUES
('What is 15% of 200?', '25', '30', '35', '40', 'B', @quant_id, 'EASY', NULL),
('If a product costs $80 after a 20% discount, what was the original price?', '$96', '$100', '$104', '$110', 'B', @quant_id, 'MEDIUM', NULL),
('A train travels 120 km in 2 hours. What is its average speed?', '50 km/h', '55 km/h', '60 km/h', '65 km/h', 'C', @quant_id, 'EASY', NULL),
('What is the compound interest on $1000 at 10% per annum for 2 years?', '$200', '$210', '$220', '$230', 'B', @quant_id, 'MEDIUM', NULL),
('If 5 workers can complete a job in 12 days, how many days will 3 workers take?', '15 days', '18 days', '20 days', '24 days', 'C', @quant_id, 'MEDIUM', NULL);

-- Verbal Ability Questions
INSERT INTO questions (question_text, option_a, option_b, option_c, option_d, correct_option, category_id, difficulty, test_id) VALUES
('Choose the synonym of "Abundant":', 'Scarce', 'Plentiful', 'Rare', 'Limited', 'B', @verbal_id, 'EASY', NULL),
('Identify the antonym of "Benevolent":', 'Kind', 'Generous', 'Malevolent', 'Helpful', 'C', @verbal_id, 'EASY', NULL),
('Complete the idiom: "A blessing in ___"', 'disguise', 'time', 'need', 'heaven', 'A', @verbal_id, 'MEDIUM', NULL),
('Which sentence is grammatically correct?', 'She don''t like coffee', 'She doesn''t likes coffee', 'She doesn''t like coffee', 'She not like coffee', 'C', @verbal_id, 'EASY', NULL),
('Choose the correct spelling:', 'Accomodate', 'Accommodate', 'Acommodate', 'Acomodate', 'B', @verbal_id, 'MEDIUM', NULL);

-- Data Interpretation Questions
INSERT INTO questions (question_text, option_a, option_b, option_c, option_d, correct_option, category_id, difficulty, test_id) VALUES
('A pie chart shows: Sales A=40%, B=30%, C=20%, D=10%. If total sales are $10,000, what is Sales B?', '$2,000', '$3,000', '$4,000', '$5,000', 'B', @data_id, 'MEDIUM', NULL),
('A bar graph shows production: Jan=100, Feb=150, Mar=200. What is the average monthly production?', '125', '140', '150', '160', 'C', @data_id, 'EASY', NULL),
('If a table shows 60% male and 40% female employees out of 500 total, how many are female?', '180', '200', '220', '240', 'B', @data_id, 'EASY', NULL),
('A line graph shows temperature: Mon=20°C, Tue=25°C, Wed=22°C. What is the percentage increase from Mon to Tue?', '20%', '25%', '30%', '35%', 'B', @data_id, 'MEDIUM', NULL),
('Sales increased from $5000 to $6500. What is the percentage increase?', '25%', '30%', '35%', '40%', 'B', @data_id, 'MEDIUM', NULL);

-- Puzzles Questions
INSERT INTO questions (question_text, option_a, option_b, option_c, option_d, correct_option, category_id, difficulty, test_id) VALUES
('If all Bloops are Razzies and all Razzies are Lazzies, then all Bloops are definitely Lazzies. True or False?', 'True', 'False', 'Cannot determine', 'Insufficient data', 'A', @puzzle_id, 'MEDIUM', NULL),
('A clock shows 3:15. What is the angle between hour and minute hands?', '0°', '7.5°', '15°', '22.5°', 'B', @puzzle_id, 'HARD', NULL),
('If you rearrange the letters "CIFAIPC" you would have the name of a(n):', 'City', 'Animal', 'Ocean', 'Country', 'C', @puzzle_id, 'MEDIUM', NULL),
('What comes next in the pattern: J, F, M, A, M, J, J, ?', 'A', 'S', 'O', 'N', 'A', @puzzle_id, 'MEDIUM', NULL),
('A man is looking at a photograph. "Brothers and sisters I have none, but that man''s father is my father''s son." Who is in the photograph?', 'His son', 'His father', 'Himself', 'His nephew', 'A', @puzzle_id, 'HARD', NULL);

-- Number Series Questions
INSERT INTO questions (question_text, option_a, option_b, option_c, option_d, correct_option, category_id, difficulty, test_id) VALUES
('Find the next number: 2, 4, 6, 8, ?', '9', '10', '11', '12', 'B', @series_id, 'EASY', NULL),
('Find the next number: 1, 4, 9, 16, 25, ?', '30', '32', '36', '40', 'C', @series_id, 'EASY', NULL),
('Find the next number: 5, 10, 20, 40, ?', '60', '70', '80', '90', 'C', @series_id, 'MEDIUM', NULL),
('Find the next number: 2, 6, 12, 20, 30, ?', '40', '42', '44', '46', 'B', @series_id, 'MEDIUM', NULL),
('Find the next number: 1, 1, 2, 3, 5, 8, ?', '11', '12', '13', '14', 'C', @series_id, 'MEDIUM', NULL);

COMMIT;
