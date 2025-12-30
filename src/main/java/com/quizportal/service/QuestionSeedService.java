package com.quizportal.service;

import com.quizportal.model.Category;
import com.quizportal.model.Question;
import com.quizportal.model.Test;
import com.quizportal.model.User;
import com.quizportal.repository.CategoryRepository;
import com.quizportal.repository.QuestionRepository;
import com.quizportal.repository.TestRepository;
import com.quizportal.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class QuestionSeedService {
    
    @Autowired
    private CategoryRepository categoryRepository;
    
    @Autowired
    private TestRepository testRepository;
    
    @Autowired
    private QuestionRepository questionRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Transactional
    public void seedQuestionsIfNeeded() {
        if (questionRepository.count() > 0) {
            System.out.println("Questions already exist, skipping seed");
            return;
        }
        
        System.out.println("Seeding questions for all categories...");
        
        Optional<User> adminOpt = userRepository.findByUsername("admin");
        if (!adminOpt.isPresent()) {
            System.out.println("Admin user not found, skipping question seed");
            return;
        }
        User admin = adminOpt.get();
        
        seedQuantitativeAptitude(admin);
        seedLogicalReasoning(admin);
        seedVerbalAbility(admin);
        seedDataInterpretation(admin);
        seedPuzzles(admin);
        seedNumberSeries(admin);
        
        System.out.println("Question seeding completed successfully!");
    }

    private void seedQuantitativeAptitude(User admin) {
        Category category = categoryRepository.findByName("Quantitative Aptitude").orElse(null);
        if (category == null) return;
        
        Test test = createTest("Quantitative Aptitude Practice", "Test your mathematical and numerical skills", 60, category, admin);
        
        addQuestion(test, category, "What is 15% of 200?", "25", "30", "35", "40", "B", "EASY");
        addQuestion(test, category, "If a product costs $80 after a 20% discount, what was the original price?", "$96", "$100", "$104", "$110", "B", "MEDIUM");
        addQuestion(test, category, "What is the value of 7² + 3²?", "52", "56", "58", "60", "C", "EASY");
        addQuestion(test, category, "A train travels 120 km in 2 hours. What is its speed in km/h?", "50", "55", "60", "65", "C", "EASY");
        addQuestion(test, category, "If 5x + 3 = 28, what is the value of x?", "4", "5", "6", "7", "B", "MEDIUM");
        addQuestion(test, category, "What is 25% of 80?", "15", "20", "25", "30", "B", "EASY");
        addQuestion(test, category, "The average of 5 numbers is 20. If one number is 30, what is the sum of the other 4?", "60", "70", "80", "90", "B", "MEDIUM");
        addQuestion(test, category, "What is the compound interest on $1000 at 10% per annum for 2 years?", "$200", "$210", "$220", "$230", "B", "HARD");
        addQuestion(test, category, "If the ratio of boys to girls is 3:2 and there are 15 boys, how many girls are there?", "8", "10", "12", "15", "B", "MEDIUM");
        addQuestion(test, category, "What is 0.75 expressed as a fraction in simplest form?", "3/4", "2/3", "4/5", "5/6", "A", "EASY");
        addQuestion(test, category, "A rectangle has length 12 cm and width 8 cm. What is its area?", "84 cm²", "92 cm²", "96 cm²", "100 cm²", "C", "EASY");
        addQuestion(test, category, "If 3/4 of a number is 60, what is the number?", "70", "75", "80", "85", "C", "MEDIUM");
        addQuestion(test, category, "What is 20% of 150 plus 30% of 100?", "55", "60", "65", "70", "B", "MEDIUM");
        addQuestion(test, category, "A shopkeeper marks up an item by 40% and then gives a 10% discount. What is the net profit percentage?", "24%", "26%", "28%", "30%", "B", "HARD");
        addQuestion(test, category, "If 2x - 5 = 15, what is x?", "8", "10", "12", "15", "B", "EASY");
        addQuestion(test, category, "What is the LCM of 12 and 18?", "30", "36", "42", "48", "B", "MEDIUM");
        addQuestion(test, category, "A car travels 240 km in 4 hours. How far will it travel in 7 hours at the same speed?", "360 km", "400 km", "420 km", "450 km", "C", "MEDIUM");
        addQuestion(test, category, "What is 35% of 200?", "60", "65", "70", "75", "C", "EASY");
        addQuestion(test, category, "If the perimeter of a square is 48 cm, what is its area?", "121 cm²", "144 cm²", "169 cm²", "196 cm²", "B", "MEDIUM");
        addQuestion(test, category, "What is the value of √144?", "10", "11", "12", "13", "C", "EASY");
        addQuestion(test, category, "A sum of money doubles itself in 8 years at simple interest. What is the rate of interest?", "10%", "12.5%", "15%", "20%", "B", "HARD");
        addQuestion(test, category, "If 40% of a number is 80, what is 60% of that number?", "100", "110", "120", "130", "C", "MEDIUM");
        addQuestion(test, category, "What is the average of 15, 25, 35, and 45?", "25", "30", "35", "40", "B", "EASY");
        addQuestion(test, category, "A man buys an article for $50 and sells it for $60. What is his profit percentage?", "15%", "20%", "25%", "30%", "B", "MEDIUM");
        addQuestion(test, category, "What is 3/5 + 2/5?", "4/5", "1", "5/5", "6/5", "B", "EASY");
    }

    private void seedLogicalReasoning(User admin) {
        Category category = categoryRepository.findByName("Logical Reasoning").orElse(null);
        if (category == null) return;
        
        Test test = createTest("Logical Reasoning Practice", "Enhance your logical thinking abilities", 60, category, admin);
        
        addQuestion(test, category, "If all roses are flowers and some flowers are red, which statement is definitely true?", "All roses are red", "Some roses are red", "Some flowers are roses", "All red things are flowers", "C", "MEDIUM");
        addQuestion(test, category, "Complete the series: 2, 6, 12, 20, 30, ?", "40", "42", "44", "46", "B", "MEDIUM");
        addQuestion(test, category, "If CAT is coded as 3120, what is DOG coded as?", "4157", "4167", "4177", "4187", "B", "MEDIUM");
        addQuestion(test, category, "Which word does not belong: Apple, Banana, Carrot, Mango?", "Apple", "Banana", "Carrot", "Mango", "C", "EASY");
        addQuestion(test, category, "If Monday is 2 days after yesterday, what day is today?", "Sunday", "Monday", "Tuesday", "Wednesday", "A", "MEDIUM");
        addQuestion(test, category, "Find the odd one out: 3, 5, 7, 9, 11", "3", "5", "7", "9", "D", "EASY");
        addQuestion(test, category, "If BOOK is written as CPPL, how is WORD written?", "XPSE", "XQSE", "WPRD", "XPRE", "A", "MEDIUM");
        addQuestion(test, category, "Complete: ACE, BDF, CEG, ?", "DFH", "DFI", "DEH", "CFH", "A", "MEDIUM");
        addQuestion(test, category, "If A=1, B=2, C=3, what is the value of CAB?", "312", "321", "123", "213", "A", "EASY");
        addQuestion(test, category, "Which number comes next: 1, 4, 9, 16, 25, ?", "30", "32", "34", "36", "D", "EASY");
        addQuestion(test, category, "If all Bloops are Razzies and all Razzies are Lazzies, then all Bloops are definitely Lazzies.", "True", "False", "Cannot be determined", "None of these", "A", "MEDIUM");
        addQuestion(test, category, "Find the missing number: 2, 5, 10, 17, 26, ?", "35", "37", "39", "41", "B", "MEDIUM");
        addQuestion(test, category, "If FRIEND is coded as GSJFOE, how is MOTHER coded?", "NPUIFS", "NPUIFS", "NPUIFS", "NPUIFS", "A", "MEDIUM");
        addQuestion(test, category, "Which is the odd one: Square, Rectangle, Triangle, Circle?", "Square", "Rectangle", "Triangle", "Circle", "D", "EASY");
        addQuestion(test, category, "Complete the analogy: Book : Pages :: Tree : ?", "Branches", "Leaves", "Roots", "Trunk", "B", "MEDIUM");
        addQuestion(test, category, "If 5 cats can catch 5 mice in 5 minutes, how many cats are needed to catch 100 mice in 100 minutes?", "5", "10", "20", "100", "A", "HARD");
        addQuestion(test, category, "Find the next letter: A, C, F, J, O, ?", "S", "T", "U", "V", "C", "MEDIUM");
        addQuestion(test, category, "If South-East becomes North and North-East becomes West, what does South become?", "North-East", "North-West", "South-East", "South-West", "A", "HARD");
        addQuestion(test, category, "Which number is different: 121, 144, 169, 180, 196?", "121", "144", "180", "196", "C", "MEDIUM");
        addQuestion(test, category, "Complete: 1, 1, 2, 3, 5, 8, ?", "11", "12", "13", "14", "C", "MEDIUM");
        addQuestion(test, category, "If PAINT is coded as 74128, what is PINT coded as?", "7128", "7218", "7182", "7281", "A", "MEDIUM");
        addQuestion(test, category, "Find the odd one: 10, 25, 45, 54, 60, 75, 80", "10", "45", "54", "75", "C", "MEDIUM");
        addQuestion(test, category, "If you rearrange the letters 'CIFAIPC' you would have the name of a(n):", "City", "Animal", "Ocean", "Country", "C", "MEDIUM");
        addQuestion(test, category, "What comes next: J, F, M, A, M, ?", "J", "A", "S", "N", "A", "MEDIUM");
        addQuestion(test, category, "If 2 is company and 3 is a crowd, what are 4 and 5?", "7", "8", "9", "10", "C", "EASY");
    }

    private void seedVerbalAbility(User admin) {
        Category category = categoryRepository.findByName("Verbal Ability").orElse(null);
        if (category == null) return;
        
        Test test = createTest("Verbal Ability Practice", "Test your language and communication skills", 60, category, admin);
        
        addQuestion(test, category, "Choose the synonym of 'ABUNDANT':", "Scarce", "Plentiful", "Rare", "Limited", "B", "EASY");
        addQuestion(test, category, "Choose the antonym of 'BRAVE':", "Courageous", "Bold", "Cowardly", "Fearless", "C", "EASY");
        addQuestion(test, category, "Fill in the blank: She is _____ intelligent than her sister.", "more", "most", "much", "many", "A", "EASY");
        addQuestion(test, category, "Identify the correctly spelled word:", "Accomodate", "Accommodate", "Acommodate", "Acomodate", "B", "MEDIUM");
        addQuestion(test, category, "Choose the correct sentence:", "He don't like coffee", "He doesn't likes coffee", "He doesn't like coffee", "He don't likes coffee", "C", "EASY");
        addQuestion(test, category, "What is the meaning of 'BENEVOLENT'?", "Cruel", "Kind", "Angry", "Sad", "B", "MEDIUM");
        addQuestion(test, category, "Choose the synonym of 'ELOQUENT':", "Silent", "Articulate", "Confused", "Boring", "B", "MEDIUM");
        addQuestion(test, category, "Fill in the blank: Neither John _____ Mary was present.", "or", "nor", "and", "but", "B", "MEDIUM");
        addQuestion(test, category, "Choose the antonym of 'ANCIENT':", "Old", "Modern", "Historic", "Traditional", "B", "EASY");
        addQuestion(test, category, "Identify the part of speech of the underlined word: She runs QUICKLY.", "Noun", "Verb", "Adjective", "Adverb", "D", "EASY");
        addQuestion(test, category, "Choose the correct form: I have _____ this book before.", "read", "red", "reading", "reads", "A", "EASY");
        addQuestion(test, category, "What does 'PROCRASTINATE' mean?", "To hurry", "To delay", "To complete", "To start", "B", "MEDIUM");
        addQuestion(test, category, "Choose the synonym of 'METICULOUS':", "Careless", "Careful", "Lazy", "Quick", "B", "MEDIUM");
        addQuestion(test, category, "Fill in the blank: The meeting has been _____ to next week.", "postponed", "preponed", "advanced", "cancelled", "A", "MEDIUM");
        addQuestion(test, category, "Choose the antonym of 'OPTIMISTIC':", "Hopeful", "Positive", "Pessimistic", "Cheerful", "C", "EASY");
        addQuestion(test, category, "Identify the error: 'Each of the students have submitted their assignments.'", "Each", "have", "their", "No error", "B", "MEDIUM");
        addQuestion(test, category, "Choose the correct preposition: She is good _____ mathematics.", "in", "at", "on", "with", "B", "EASY");
        addQuestion(test, category, "What is the plural of 'CRISIS'?", "Crisises", "Crises", "Crisis", "Crisiss", "B", "MEDIUM");
        addQuestion(test, category, "Choose the synonym of 'DILIGENT':", "Lazy", "Hardworking", "Careless", "Slow", "B", "EASY");
        addQuestion(test, category, "Fill in the blank: He has been working here _____ 2010.", "from", "since", "for", "till", "B", "MEDIUM");
        addQuestion(test, category, "Choose the antonym of 'GENEROUS':", "Kind", "Giving", "Stingy", "Helpful", "C", "EASY");
        addQuestion(test, category, "Identify the figure of speech: 'Time is money'", "Simile", "Metaphor", "Personification", "Hyperbole", "B", "MEDIUM");
        addQuestion(test, category, "Choose the correct article: He is _____ honest man.", "a", "an", "the", "no article", "B", "EASY");
        addQuestion(test, category, "What does 'AMBIGUOUS' mean?", "Clear", "Unclear", "Simple", "Direct", "B", "MEDIUM");
        addQuestion(test, category, "Choose the synonym of 'FRUGAL':", "Wasteful", "Economical", "Expensive", "Luxurious", "B", "MEDIUM");
    }

    private void seedDataInterpretation(User admin) {
        Category category = categoryRepository.findByName("Data Interpretation").orElse(null);
        if (category == null) return;
        
        Test test = createTest("Data Interpretation Practice", "Analyze and interpret data effectively", 60, category, admin);
        
        addQuestion(test, category, "A company's sales in Q1, Q2, Q3, Q4 were 100, 150, 200, 250 respectively. What is the average quarterly sales?", "150", "175", "200", "225", "B", "EASY");
        addQuestion(test, category, "If a pie chart shows 25% for Product A, what is the angle of that sector?", "45°", "60°", "90°", "120°", "C", "EASY");
        addQuestion(test, category, "A bar graph shows sales of 50, 75, 100, 125 for 4 months. What is the percentage increase from month 1 to month 4?", "100%", "125%", "150%", "175%", "C", "MEDIUM");
        addQuestion(test, category, "In a table, if total revenue is 1000 and profit is 200, what is the profit margin?", "10%", "15%", "20%", "25%", "C", "MEDIUM");
        addQuestion(test, category, "A line graph shows temperature rising from 20°C to 35°C over 5 hours. What is the average rate of increase per hour?", "2°C", "3°C", "4°C", "5°C", "B", "MEDIUM");
        addQuestion(test, category, "If a histogram shows frequencies 10, 20, 30, 40, what is the total frequency?", "80", "90", "100", "110", "C", "EASY");
        addQuestion(test, category, "A table shows: Product A sold 100 units at $10 each. What is the total revenue?", "$900", "$1000", "$1100", "$1200", "B", "EASY");
        addQuestion(test, category, "In a scatter plot, if most points lie close to a line going up from left to right, what does this indicate?", "Negative correlation", "Positive correlation", "No correlation", "Random distribution", "B", "MEDIUM");
        addQuestion(test, category, "A pie chart shows: A=30%, B=40%, C=?. What is C?", "20%", "25%", "30%", "35%", "C", "EASY");
        addQuestion(test, category, "If a bar chart shows values 50, 100, 150, what is the ratio of the first to the third bar?", "1:2", "1:3", "2:3", "1:4", "B", "EASY");
        addQuestion(test, category, "A table shows sales increased from 500 to 750. What is the percentage increase?", "40%", "45%", "50%", "55%", "C", "MEDIUM");
        addQuestion(test, category, "In a frequency distribution, if the mode is 25, what does this mean?", "Average is 25", "25 appears most frequently", "Median is 25", "Range is 25", "B", "EASY");
        addQuestion(test, category, "A line graph shows profit of 100, 150, 200, 250 over 4 years. What is the trend?", "Decreasing", "Constant", "Increasing", "Fluctuating", "C", "EASY");
        addQuestion(test, category, "If a table shows expenses of 200, 300, 400, 500, what is the median?", "300", "325", "350", "375", "C", "EASY");
        addQuestion(test, category, "A bar graph shows: Jan=100, Feb=120, Mar=140. What is the average?", "110", "115", "120", "125", "C", "EASY");
        addQuestion(test, category, "In a pie chart, if one sector is 120°, what percentage does it represent?", "25%", "30%", "33.33%", "40%", "C", "MEDIUM");
        addQuestion(test, category, "A table shows: Revenue=1000, Cost=700. What is the profit?", "200", "250", "300", "350", "C", "EASY");
        addQuestion(test, category, "If a histogram shows the highest bar at 30-40 range, what is the modal class?", "20-30", "30-40", "40-50", "50-60", "B", "EASY");
        addQuestion(test, category, "A line graph shows values: 10, 15, 20, 25. What is the rate of change?", "3", "4", "5", "6", "C", "EASY");
        addQuestion(test, category, "In a table, if Q1=100, Q2=150, Q3=200, Q4=250, what is the total annual value?", "600", "650", "700", "750", "C", "EASY");
        addQuestion(test, category, "A bar chart shows sales doubled from Year 1 to Year 2. If Year 1 was 50, what is Year 2?", "75", "100", "125", "150", "B", "EASY");
        addQuestion(test, category, "If a pie chart has 4 equal sectors, what is the angle of each?", "60°", "75°", "90°", "120°", "C", "EASY");
        addQuestion(test, category, "A table shows: Product A=40%, Product B=35%, Product C=?. What is Product C?", "20%", "25%", "30%", "35%", "B", "EASY");
        addQuestion(test, category, "In a frequency table, if total frequency is 100 and one class has 25, what is its relative frequency?", "0.20", "0.25", "0.30", "0.35", "B", "EASY");
        addQuestion(test, category, "A line graph shows temperature: 20°, 25°, 30°, 35°. What is the average?", "25°", "27.5°", "30°", "32.5°", "B", "EASY");
    }

    private void seedPuzzles(User admin) {
        Category category = categoryRepository.findByName("Puzzles").orElse(null);
        if (category == null) return;
        
        Test test = createTest("Puzzles Practice", "Challenge yourself with brain teasers", 60, category, admin);
        
        addQuestion(test, category, "I am an odd number. Take away one letter and I become even. What number am I?", "Five", "Seven", "Nine", "Eleven", "B", "MEDIUM");
        addQuestion(test, category, "What has keys but no locks, space but no room, and you can enter but can't go inside?", "House", "Keyboard", "Piano", "Car", "B", "MEDIUM");
        addQuestion(test, category, "If you have me, you want to share me. If you share me, you don't have me. What am I?", "Money", "Secret", "Food", "Time", "B", "MEDIUM");
        addQuestion(test, category, "What comes once in a minute, twice in a moment, but never in a thousand years?", "Letter M", "Letter O", "Letter T", "Letter N", "A", "MEDIUM");
        addQuestion(test, category, "A farmer has 17 sheep. All but 9 die. How many are left?", "8", "9", "10", "17", "B", "EASY");
        addQuestion(test, category, "What has a head and a tail but no body?", "Snake", "Coin", "Arrow", "Comet", "B", "EASY");
        addQuestion(test, category, "If two's company and three's a crowd, what are four and five?", "Seven", "Eight", "Nine", "Ten", "C", "MEDIUM");
        addQuestion(test, category, "What gets wetter as it dries?", "Sponge", "Towel", "Cloth", "Paper", "B", "EASY");
        addQuestion(test, category, "A man pushes his car to a hotel and tells the owner he's bankrupt. Why?", "Playing Monopoly", "Car broke down", "Lost his job", "Gambling", "A", "HARD");
        addQuestion(test, category, "What can travel around the world while staying in a corner?", "Stamp", "Spider", "Ant", "Dust", "A", "MEDIUM");
        addQuestion(test, category, "The more you take, the more you leave behind. What am I?", "Footsteps", "Memories", "Time", "Money", "A", "MEDIUM");
        addQuestion(test, category, "What has many teeth but cannot bite?", "Saw", "Comb", "Rake", "Gear", "B", "EASY");
        addQuestion(test, category, "What goes up but never comes down?", "Balloon", "Age", "Temperature", "Airplane", "B", "EASY");
        addQuestion(test, category, "I have cities but no houses, forests but no trees, and water but no fish. What am I?", "Map", "Globe", "Atlas", "Book", "A", "MEDIUM");
        addQuestion(test, category, "What has one eye but cannot see?", "Needle", "Potato", "Storm", "Cyclone", "A", "EASY");
        addQuestion(test, category, "What can you catch but not throw?", "Ball", "Cold", "Fish", "Frisbee", "B", "EASY");
        addQuestion(test, category, "What has hands but cannot clap?", "Clock", "Statue", "Doll", "Robot", "A", "EASY");
        addQuestion(test, category, "What runs but never walks, has a mouth but never talks?", "River", "Clock", "Car", "Train", "A", "MEDIUM");
        addQuestion(test, category, "What has a neck but no head?", "Bottle", "Giraffe", "Shirt", "Vase", "A", "EASY");
        addQuestion(test, category, "What gets broken without being held?", "Promise", "Glass", "Egg", "Heart", "A", "MEDIUM");
        addQuestion(test, category, "What has four fingers and a thumb but is not alive?", "Glove", "Hand", "Robot", "Statue", "A", "EASY");
        addQuestion(test, category, "What can fill a room but takes up no space?", "Light", "Air", "Sound", "Smell", "A", "MEDIUM");
        addQuestion(test, category, "What belongs to you but others use it more than you?", "Name", "Phone", "Car", "House", "A", "MEDIUM");
        addQuestion(test, category, "What has a bottom at the top?", "Leg", "Mountain", "Tree", "Building", "A", "HARD");
        addQuestion(test, category, "What goes through cities and fields but never moves?", "Road", "River", "Wind", "Train", "A", "MEDIUM");
    }

    private void seedNumberSeries(User admin) {
        Category category = categoryRepository.findByName("Number Series").orElse(null);
        if (category == null) return;
        
        Test test = createTest("Number Series Practice", "Master patterns and sequences", 60, category, admin);
        
        addQuestion(test, category, "Find the next number: 2, 4, 6, 8, ?", "9", "10", "11", "12", "B", "EASY");
        addQuestion(test, category, "Find the next number: 1, 4, 9, 16, 25, ?", "30", "32", "36", "40", "C", "EASY");
        addQuestion(test, category, "Find the next number: 5, 10, 15, 20, ?", "22", "24", "25", "30", "C", "EASY");
        addQuestion(test, category, "Find the next number: 2, 6, 12, 20, 30, ?", "40", "42", "44", "46", "B", "MEDIUM");
        addQuestion(test, category, "Find the next number: 1, 1, 2, 3, 5, 8, ?", "11", "12", "13", "14", "C", "MEDIUM");
        addQuestion(test, category, "Find the next number: 3, 6, 12, 24, ?", "36", "42", "48", "54", "C", "EASY");
        addQuestion(test, category, "Find the next number: 100, 90, 80, 70, ?", "50", "55", "60", "65", "C", "EASY");
        addQuestion(test, category, "Find the next number: 1, 8, 27, 64, ?", "100", "125", "144", "216", "B", "MEDIUM");
        addQuestion(test, category, "Find the next number: 2, 5, 10, 17, 26, ?", "35", "37", "39", "41", "B", "MEDIUM");
        addQuestion(test, category, "Find the next number: 7, 14, 21, 28, ?", "32", "34", "35", "36", "C", "EASY");
        addQuestion(test, category, "Find the next number: 1, 3, 7, 15, 31, ?", "47", "55", "63", "71", "C", "MEDIUM");
        addQuestion(test, category, "Find the next number: 10, 20, 40, 80, ?", "120", "140", "160", "180", "C", "EASY");
        addQuestion(test, category, "Find the next number: 5, 11, 17, 23, ?", "27", "29", "31", "33", "B", "EASY");
        addQuestion(test, category, "Find the next number: 2, 3, 5, 7, 11, ?", "12", "13", "14", "15", "B", "MEDIUM");
        addQuestion(test, category, "Find the next number: 1, 4, 10, 22, 46, ?", "84", "88", "92", "94", "D", "HARD");
        addQuestion(test, category, "Find the next number: 3, 9, 27, 81, ?", "162", "216", "243", "324", "C", "MEDIUM");
        addQuestion(test, category, "Find the next number: 11, 13, 17, 19, 23, ?", "27", "29", "31", "33", "B", "MEDIUM");
        addQuestion(test, category, "Find the next number: 1, 2, 4, 7, 11, 16, ?", "20", "21", "22", "23", "C", "MEDIUM");
        addQuestion(test, category, "Find the next number: 50, 45, 40, 35, ?", "25", "28", "30", "32", "C", "EASY");
        addQuestion(test, category, "Find the next number: 4, 9, 16, 25, 36, ?", "42", "45", "49", "54", "C", "EASY");
        addQuestion(test, category, "Find the next number: 6, 12, 24, 48, ?", "72", "84", "96", "108", "C", "EASY");
        addQuestion(test, category, "Find the next number: 1, 5, 13, 25, 41, ?", "55", "59", "61", "65", "C", "MEDIUM");
        addQuestion(test, category, "Find the next number: 8, 16, 24, 32, ?", "36", "38", "40", "42", "C", "EASY");
        addQuestion(test, category, "Find the next number: 2, 8, 18, 32, ?", "48", "50", "52", "54", "B", "MEDIUM");
        addQuestion(test, category, "Find the next number: 15, 30, 45, 60, ?", "70", "72", "75", "80", "C", "EASY");
    }

    private Test createTest(String title, String description, int timePerQuestion, Category category, User createdBy) {
        Test test = new Test();
        test.setTitle(title);
        test.setDescription(description);
        test.setTimePerQuestion(timePerQuestion);
        test.setCategory(category);
        test.setCreatedBy(createdBy);
        test.setActive(true);
        test.setCreatedAt(LocalDateTime.now());
        test.setTotalTimeMinutes(0);
        return testRepository.save(test);
    }
    
    private void addQuestion(Test test, Category category, String questionText, String optionA, 
                            String optionB, String optionC, String optionD, String correctOption, String difficulty) {
        addQuestion(test, category, questionText, optionA, optionB, optionC, optionD, correctOption, difficulty, null, null);
    }
    
    private void addQuestion(Test test, Category category, String questionText, String optionA, 
                            String optionB, String optionC, String optionD, String correctOption, 
                            String difficulty, String explanation, String steps) {
        Question question = new Question();
        question.setQuestionText(questionText);
        question.setOptionA(optionA);
        question.setOptionB(optionB);
        question.setOptionC(optionC);
        question.setOptionD(optionD);
        question.setCorrectOption(correctOption);
        question.setTest(test);
        question.setCategory(category);
        question.setDifficulty(difficulty);
        
        // Set explanation and steps if provided
        if (explanation != null) {
            question.setExplanation(explanation);
        } else {
            // Generate default explanation based on correct option
            String correctAnswer = getOptionValue(correctOption, optionA, optionB, optionC, optionD);
            question.setExplanation("The correct answer is " + correctAnswer + ".");
        }
        
        if (steps != null) {
            question.setSteps(steps);
        } else {
            // Generate default step
            String correctAnswer = getOptionValue(correctOption, optionA, optionB, optionC, optionD);
            question.setSteps("The correct answer is option " + correctOption + ": " + correctAnswer);
        }
        
        questionRepository.save(question);
    }
    
    private String getOptionValue(String option, String optionA, String optionB, String optionC, String optionD) {
        switch (option) {
            case "A": return optionA;
            case "B": return optionB;
            case "C": return optionC;
            case "D": return optionD;
            default: return "";
        }
    }
}
