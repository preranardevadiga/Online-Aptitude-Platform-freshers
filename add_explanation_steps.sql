-- Migration Script: Add Explanation and Steps to Questions Table
-- Date: 2024
-- Description: Adds explanation and step-by-step solution fields to questions

-- Add new columns to questions table
ALTER TABLE questions 
ADD COLUMN IF NOT EXISTS explanation TEXT,
ADD COLUMN IF NOT EXISTS steps TEXT;

-- Update existing questions with default explanations (optional)
-- This will set a basic explanation for questions that don't have one
UPDATE questions 
SET explanation = CONCAT('The correct answer is option ', correct_option, '.')
WHERE explanation IS NULL OR explanation = '';

-- Update existing questions with default steps (optional)
-- This will set a basic step for questions that don't have one
UPDATE questions 
SET steps = CONCAT('The correct answer is option ', correct_option, ': ', 
    CASE correct_option
        WHEN 'A' THEN option_a
        WHEN 'B' THEN option_b
        WHEN 'C' THEN option_c
        WHEN 'D' THEN option_d
        ELSE ''
    END)
WHERE steps IS NULL OR steps = '';

-- Sample data: Add detailed explanations for some questions
-- You can customize these based on your actual questions

-- Example 1: Percentage question
UPDATE questions 
SET explanation = 'To find 15% of 200, multiply 200 by 0.15 (which is 15/100).',
    steps = 'Step 1: Convert percentage to decimal: 15% = 15/100 = 0.15
Step 2: Multiply the number by the decimal: 200 × 0.15 = 30
Step 3: Therefore, 15% of 200 is 30'
WHERE question_text LIKE '%15% of 200%';

-- Example 2: Discount question
UPDATE questions 
SET explanation = 'If a product costs $80 after a 20% discount, we need to find the original price. Let x be the original price. After 20% discount, the price is 80% of x, which equals $80.',
    steps = 'Step 1: Let original price = x
Step 2: After 20% discount, price = 80% of x = 0.8x
Step 3: We know 0.8x = $80
Step 4: Solve for x: x = 80 / 0.8 = $100
Step 5: Therefore, the original price was $100'
WHERE question_text LIKE '%$80 after a 20% discount%';

-- Example 3: Square calculation
UPDATE questions 
SET explanation = 'To find 7² + 3², we calculate each square separately and then add them.',
    steps = 'Step 1: Calculate 7² = 7 × 7 = 49
Step 2: Calculate 3² = 3 × 3 = 9
Step 3: Add the results: 49 + 9 = 58
Step 4: Therefore, 7² + 3² = 58'
WHERE question_text LIKE '%7² + 3²%' OR question_text LIKE '%7^2 + 3^2%';

-- Example 4: Speed calculation
UPDATE questions 
SET explanation = 'Speed is calculated by dividing distance by time. The train travels 120 km in 2 hours.',
    steps = 'Step 1: Use the formula: Speed = Distance / Time
Step 2: Distance = 120 km
Step 3: Time = 2 hours
Step 4: Speed = 120 / 2 = 60 km/h
Step 5: Therefore, the train''s speed is 60 km/h'
WHERE question_text LIKE '%train travels 120 km in 2 hours%';

-- Example 5: Equation solving
UPDATE questions 
SET explanation = 'To solve 5x + 3 = 28, we need to isolate x by performing inverse operations.',
    steps = 'Step 1: Start with the equation: 5x + 3 = 28
Step 2: Subtract 3 from both sides: 5x = 28 - 3
Step 3: Simplify: 5x = 25
Step 4: Divide both sides by 5: x = 25 / 5
Step 5: Therefore, x = 5'
WHERE question_text LIKE '%5x + 3 = 28%';

-- Verify the changes
SELECT 
    id,
    question_text,
    correct_option,
    CASE 
        WHEN explanation IS NOT NULL AND explanation != '' THEN 'Has Explanation'
        ELSE 'No Explanation'
    END as explanation_status,
    CASE 
        WHEN steps IS NOT NULL AND steps != '' THEN 'Has Steps'
        ELSE 'No Steps'
    END as steps_status
FROM questions
LIMIT 10;

-- Check total questions with and without explanations
SELECT 
    COUNT(*) as total_questions,
    SUM(CASE WHEN explanation IS NOT NULL AND explanation != '' THEN 1 ELSE 0 END) as with_explanation,
    SUM(CASE WHEN steps IS NOT NULL AND steps != '' THEN 1 ELSE 0 END) as with_steps
FROM questions;

COMMIT;
