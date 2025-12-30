import { useEffect, useRef, useState } from 'react';
import { useNavigate, useParams } from 'react-router-dom';
import { userService } from '../services/api';
import './TakeTest.css';

function TakeTest() {
  const { testId } = useParams();
  const [questions, setQuestions] = useState([]);
  const [currentQuestion, setCurrentQuestion] = useState(0);
  const [answers, setAnswers] = useState({});
  const [timeLeft, setTimeLeft] = useState(0);
  const [testInfo, setTestInfo] = useState(null);
  const [startTime] = useState(Date.now());
  const [isSubmitting, setIsSubmitting] = useState(false);
  const navigate = useNavigate();
  const timerRef = useRef(null);

  useEffect(() => {
    loadTest();
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [testId]);

  useEffect(() => {
    if (timeLeft > 0 && !isSubmitting) {
      timerRef.current = setTimeout(() => setTimeLeft(timeLeft - 1), 1000);
      return () => clearTimeout(timerRef.current);
    } else if (timeLeft === 0 && questions.length > 0 && testInfo && !isSubmitting) {
      handleNext();
    }
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [timeLeft, questions.length, isSubmitting]);

  const loadTest = async () => {
    try {
      // Get test info first
      const testResponse = await userService.getActiveTests();
      const test = testResponse.data.find(t => t.id === parseInt(testId));
      
      if (!test) {
        alert('Test not found');
        navigate('/user/dashboard');
        return;
      }
      
      // Get category name from test
      const categoryName = test.categoryName || test.title.split(' ')[0]; // Extract category from title
      
      // Get 5 random questions for this category
      const response = await userService.getRandomQuestions(categoryName, 5);
      const questionsData = response.data;
      
      if (questionsData.length === 0) {
        alert('No questions available for this test');
        navigate('/user/dashboard');
        return;
      }
      
      setQuestions(questionsData);
      setTestInfo(test);
      setTimeLeft(test.timePerQuestion);
    } catch (err) {
      console.error('Error loading test:', err);
      alert('Failed to load test. Please try again.');
      navigate('/user/dashboard');
    }
  };

  const handleAnswer = (option) => {
    setAnswers({
      ...answers,
      [questions[currentQuestion].id]: option
    });
  };

  const handlePrevious = () => {
    if (currentQuestion > 0) {
      setCurrentQuestion(currentQuestion - 1);
      setTimeLeft(testInfo.timePerQuestion);
    }
  };

  const handleNext = () => {
    if (isSubmitting) return;
    
    if (currentQuestion < questions.length - 1) {
      setCurrentQuestion(currentQuestion + 1);
      setTimeLeft(testInfo.timePerQuestion);
    } else {
      handleSubmit();
    }
  };

  const handleSubmit = async () => {
    if (isSubmitting) return;
    setIsSubmitting(true);
    
    const timeTaken = Math.floor((Date.now() - startTime) / 1000);
    
    console.log('Submitting test with:', {
      testId: parseInt(testId),
      answers: answers,
      timeTakenSeconds: timeTaken,
      questionCount: Object.keys(answers).length
    });
    
    try {
      const response = await userService.submitTest({
        testId: parseInt(testId),
        answers: answers,
        timeTakenSeconds: timeTaken
      });
      console.log('Submit response:', response.data);
      navigate(`/user/result/${response.data.id}`);
    } catch (err) {
      console.error('Error submitting test:', err);
      console.error('Error details:', err.response?.data);
      alert(`Failed to submit test: ${err.response?.data?.message || err.message}`);
      setIsSubmitting(false);
    }
  };

  if (!questions.length || !testInfo) {
    return (
      <div className="take-test">
        <div className="loading-container">
          <div className="loading-spinner">Loading test...</div>
        </div>
      </div>
    );
  }

  const question = questions[currentQuestion];
  const progress = ((currentQuestion + 1) / questions.length) * 100;
  const timerPercentage = (timeLeft / testInfo.timePerQuestion) * 100;

  return (
    <div className="take-test">
      <div className="test-header">
        <div className="test-title-section">
          <h2>{testInfo.title}</h2>
          <div className="test-progress">
            <span className="progress-text">
              Question {currentQuestion + 1} of 5
            </span>
            <div className="progress-bar">
              <div className="progress-fill" style={{ width: `${progress}%` }}></div>
            </div>
          </div>
        </div>
        <div className={`timer ${timeLeft <= 10 ? 'timer-warning' : ''}`}>
          <div className="timer-icon">⏱️</div>
          <div className="timer-content">
            <div className="timer-text">{timeLeft}s</div>
            <div className="timer-bar">
              <div 
                className="timer-fill" 
                style={{ width: `${timerPercentage}%` }}
              ></div>
            </div>
          </div>
        </div>
      </div>
      
      <div className="question-container">
        <div className="question-number">Question {currentQuestion + 1}</div>
        <h3 className="question-text">{question.questionText}</h3>
        
        <div className="options">
          {['A', 'B', 'C', 'D'].map((option) => (
            <div
              key={option}
              className={`option ${answers[question.id] === option ? 'selected' : ''}`}
              onClick={() => handleAnswer(option)}
            >
              <input
                type="radio"
                name="answer"
                checked={answers[question.id] === option}
                onChange={() => {}}
              />
              <span className="option-label">{option}</span>
              <span className="option-text">{question[`option${option}`]}</span>
            </div>
          ))}
        </div>
        
        <div className="test-actions">
          <button 
            className="btn btn-previous" 
            onClick={handlePrevious}
            disabled={currentQuestion === 0 || isSubmitting}
          >
            <span className="btn-icon">←</span>
            Previous
          </button>
          <button 
            className="btn btn-next" 
            onClick={handleNext}
            disabled={isSubmitting}
          >
            {isSubmitting ? (
              'Submitting...'
            ) : currentQuestion < questions.length - 1 ? (
              <>
                Next Question
                <span className="btn-icon">→</span>
              </>
            ) : (
              <>
                Submit Test
                <span className="btn-icon">✓</span>
              </>
            )}
          </button>
        </div>
      </div>
    </div>
  );
}

export default TakeTest;
