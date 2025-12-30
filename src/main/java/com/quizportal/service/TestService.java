package com.quizportal.service;

import com.quizportal.dto.*;
import com.quizportal.model.*;
import com.quizportal.repository.*;
import com.quizportal.security.UserDetailsImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class TestService {
    
    @Autowired
    private TestRepository testRepository;
    
    @Autowired
    private QuestionRepository questionRepository;
    
    @Autowired
    private ResultRepository resultRepository;
    
    @Autowired
    private UserAnswerRepository userAnswerRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    public TestResponse createTest(TestRequest request) {
        UserDetailsImpl userDetails = (UserDetailsImpl) SecurityContextHolder.getContext()
            .getAuthentication().getPrincipal();
        User user = userRepository.findById(userDetails.getId())
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        Test test = new Test();
        test.setTitle(request.getTitle());
        test.setDescription(request.getDescription());
        test.setTimePerQuestion(request.getTimePerQuestion());
        test.setCreatedBy(user);
        test.setActive(true);
        
        test = testRepository.save(test);
        return mapToTestResponse(test);
    }
    
    public QuestionResponse addQuestion(QuestionRequest request) {
        Test test = testRepository.findById(request.getTestId())
            .orElseThrow(() -> new RuntimeException("Test not found"));
        
        Question question = new Question();
        question.setQuestionText(request.getQuestionText());
        question.setOptionA(request.getOptionA());
        question.setOptionB(request.getOptionB());
        question.setOptionC(request.getOptionC());
        question.setOptionD(request.getOptionD());
        question.setCorrectOption(request.getCorrectOption());
        question.setTest(test);
        
        question = questionRepository.save(question);
        return mapToQuestionResponse(question, true);
    }
    
    public List<TestResponse> getAllTests() {
        return testRepository.findAll().stream()
            .map(this::mapToTestResponse)
            .collect(Collectors.toList());
    }
    
    public List<TestResponse> getActiveTests() {
        return testRepository.findByActiveTrue().stream()
            .map(this::mapToTestResponse)
            .collect(Collectors.toList());
    }
    
    public List<QuestionResponse> getQuestionsByTestId(Long testId, boolean includeCorrectOption) {
        return questionRepository.findByTestId(testId).stream()
            .map(q -> mapToQuestionResponse(q, includeCorrectOption))
            .collect(Collectors.toList());
    }
    
    @Autowired
    private TestAttemptService testAttemptService;
    
    @Transactional
    public ResultResponse submitTest(SubmitTestRequest request) {
        UserDetailsImpl userDetails = (UserDetailsImpl) SecurityContextHolder.getContext()
            .getAuthentication().getPrincipal();
        User user = userRepository.findById(userDetails.getId())
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        Test test = testRepository.findById(request.getTestId())
            .orElseThrow(() -> new RuntimeException("Test not found"));
        
        // Get the questions that were answered (from the submitted answers)
        List<Long> questionIds = new java.util.ArrayList<>(request.getAnswers().keySet());
        List<Question> questions = questionRepository.findAllById(questionIds);
        
        int correctAnswers = 0;
        
        Result result = new Result();
        result.setUser(user);
        result.setTest(test);
        result.setTotalQuestions(questions.size());
        result.setSubmittedAt(LocalDateTime.now());
        result.setCorrectAnswers(0); // Initialize to 0
        result.setPercentage(0.0);
        result.setScore(0.0);
        result.setAccuracy(0.0);
        result.setCompleted(false);
        result.setAutoSubmitted(false);
        result.setTimeTakenSeconds(0);
        result = resultRepository.save(result);
        
        for (Question question : questions) {
            String selectedOption = request.getAnswers().get(question.getId());
            boolean isCorrect = selectedOption != null && 
                              selectedOption.equals(question.getCorrectOption());
            
            if (isCorrect) {
                correctAnswers++;
            }
            
            UserAnswer userAnswer = new UserAnswer();
            userAnswer.setResult(result);
            userAnswer.setQuestion(question);
            userAnswer.setSelectedOption(selectedOption != null ? selectedOption : "");
            userAnswer.setIsCorrect(isCorrect);
            userAnswerRepository.save(userAnswer);
        }
        
        double percentage = questions.size() > 0 ? 
            (correctAnswers * 100.0) / questions.size() : 0.0;
        result.setCorrectAnswers(correctAnswers);
        result.setPercentage(percentage);
        result.setScore(percentage);
        result.setAccuracy(percentage);
        result.setCompleted(true);
        result.setAutoSubmitted(request.getAutoSubmitted() != null ? request.getAutoSubmitted() : false);
        result.setTimeTakenSeconds(request.getTimeTakenSeconds() != null ? request.getTimeTakenSeconds() : 0);
        resultRepository.save(result);
        
        // Create TestAttempt record for tracking
        TestAttempt attempt = testAttemptService.createAttempt(user, test);
        testAttemptService.completeAttempt(attempt, result, request.getTimeTakenSeconds(), request.getAutoSubmitted());
        
        return mapToResultResponse(result);
    }
    
    public List<ResultResponse> getAllResults() {
        return resultRepository.findAll().stream()
            .map(this::mapToResultResponse)
            .collect(Collectors.toList());
    }
    
    public List<ResultResponse> getUserResults() {
        UserDetailsImpl userDetails = (UserDetailsImpl) SecurityContextHolder.getContext()
            .getAuthentication().getPrincipal();
        return resultRepository.findByUserId(userDetails.getId()).stream()
            .map(this::mapToResultResponse)
            .collect(Collectors.toList());
    }
    
    public List<QuestionResponse> getQuestionsByTopic(String topicName) {
        return questionRepository.findByCategoryName(topicName).stream()
            .map(q -> mapToQuestionResponse(q, false))
            .collect(Collectors.toList());
    }
    
    public List<QuestionResponse> getRandomQuestionsByTopic(String topicName, int count) {
        List<Question> allQuestions = questionRepository.findByCategoryName(topicName);
        
        // Shuffle the list to get random questions
        java.util.Collections.shuffle(allQuestions);
        
        // Take only the requested count
        return allQuestions.stream()
            .limit(count)
            .map(q -> mapToQuestionResponse(q, false))
            .collect(Collectors.toList());
    }
    
    public DetailedResultResponse getDetailedResult(Long resultId) {
        UserDetailsImpl userDetails = (UserDetailsImpl) SecurityContextHolder.getContext()
            .getAuthentication().getPrincipal();
        
        Result result = resultRepository.findById(resultId)
            .orElseThrow(() -> new RuntimeException("Result not found"));
        
        // Verify the result belongs to the current user
        if (!result.getUser().getId().equals(userDetails.getId())) {
            throw new RuntimeException("Unauthorized access to result");
        }
        
        // Get all user answers for this result
        List<UserAnswer> userAnswers = userAnswerRepository.findByResultId(resultId);
        
        // Map to detailed question results
        List<QuestionResultDetail> questionResults = userAnswers.stream()
            .map(this::mapToQuestionResultDetail)
            .collect(Collectors.toList());
        
        DetailedResultResponse response = new DetailedResultResponse();
        response.setId(result.getId());
        response.setTestName(result.getTest().getTitle());
        response.setTotalQuestions(result.getTotalQuestions());
        response.setCorrectAnswers(result.getCorrectAnswers());
        response.setPercentage(result.getPercentage());
        response.setSubmittedAt(result.getSubmittedAt());
        response.setTimeTakenSeconds(result.getTimeTakenSeconds());
        response.setQuestionResults(questionResults);
        
        return response;
    }
    
    private QuestionResultDetail mapToQuestionResultDetail(UserAnswer userAnswer) {
        Question question = userAnswer.getQuestion();
        
        QuestionResultDetail detail = new QuestionResultDetail();
        detail.setQuestionId(question.getId());
        detail.setQuestionText(question.getQuestionText());
        detail.setOptionA(question.getOptionA());
        detail.setOptionB(question.getOptionB());
        detail.setOptionC(question.getOptionC());
        detail.setOptionD(question.getOptionD());
        detail.setUserAnswer(userAnswer.getSelectedOption());
        detail.setCorrectAnswer(question.getCorrectOption());
        detail.setIsCorrect(userAnswer.getIsCorrect());
        detail.setExplanation(question.getExplanation() != null ? question.getExplanation() : "No explanation available");
        
        // Parse steps from JSON string or delimited string
        List<String> steps = new java.util.ArrayList<>();
        if (question.getSteps() != null && !question.getSteps().isEmpty()) {
            // If steps are stored as JSON array string, parse it
            // For now, assuming steps are stored as newline-delimited string
            String[] stepArray = question.getSteps().split("\\n");
            for (String step : stepArray) {
                if (!step.trim().isEmpty()) {
                    steps.add(step.trim());
                }
            }
        }
        detail.setSteps(steps);
        
        return detail;
    }
    
    public TestResponse mapToTestResponse(Test test) {
        TestResponse response = new TestResponse();
        response.setId(test.getId());
        response.setTitle(test.getTitle());
        response.setDescription(test.getDescription());
        response.setTimePerQuestion(test.getTimePerQuestion());
        response.setTotalQuestions(test.getQuestions().size());
        response.setCreatedAt(test.getCreatedAt());
        response.setCreatedBy(test.getCreatedBy() != null ? test.getCreatedBy().getFullName() : "Admin");
        response.setActive(test.getActive());
        response.setTotalTimeMinutes(test.getTotalTimeMinutes());
        response.setCategoryName(test.getCategory() != null ? test.getCategory().getName() : null);
        return response;
    }
    
    private QuestionResponse mapToQuestionResponse(Question question, boolean includeCorrectOption) {
        QuestionResponse response = new QuestionResponse();
        response.setId(question.getId());
        response.setQuestionText(question.getQuestionText());
        response.setOptionA(question.getOptionA());
        response.setOptionB(question.getOptionB());
        response.setOptionC(question.getOptionC());
        response.setOptionD(question.getOptionD());
        if (includeCorrectOption) {
            response.setCorrectOption(question.getCorrectOption());
        }
        return response;
    }
    
    private ResultResponse mapToResultResponse(Result result) {
        ResultResponse response = new ResultResponse();
        response.setId(result.getId());
        response.setTestName(result.getTest().getTitle());
        response.setUserName(result.getUser().getFullName());
        response.setTotalQuestions(result.getTotalQuestions());
        response.setCorrectAnswers(result.getCorrectAnswers());
        response.setPercentage(result.getPercentage());
        response.setSubmittedAt(result.getSubmittedAt());
        response.setScore(result.getScore());
        response.setAccuracy(result.getPercentage());
        response.setCompleted(true);
        response.setTimeTakenSeconds(result.getTimeTakenSeconds());
        response.setAutoSubmitted(result.getAutoSubmitted());
        
        // Add category name
        if (result.getTest().getCategory() != null) {
            response.setAttemptNumber(1); // Will be updated by TestAttempt
        }
        
        return response;
    }
}
