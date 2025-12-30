import axios from 'axios';

const API_URL = 'http://localhost:8080/api';

const api = axios.create({
  baseURL: API_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

api.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem('token');
    if (token) {
      config.headers.Authorization = `Bearer ${token}`;
    }
    return config;
  },
  (error) => {
    return Promise.reject(error);
  }
);

export const authService = {
  login: (credentials) => api.post('/auth/login', credentials),
  signup: (userData) => api.post('/auth/signup', userData),
};

export const adminService = {
  createTest: (testData) => api.post('/admin/tests', testData),
  addQuestion: (questionData) => api.post('/admin/questions', questionData),
  getAllTests: () => api.get('/admin/tests'),
  getQuestions: (testId) => api.get(`/admin/tests/${testId}/questions`),
  getAllResults: () => api.get('/admin/results'),
};

export const userService = {
  getActiveTests: () => api.get('/user/tests'),
  getTestQuestions: (testId) => api.get(`/user/tests/${testId}/questions`),
  submitTest: (submitData) => api.post('/user/tests/submit', submitData),
  getMyResults: () => api.get('/user/results'),
  getDetailedResult: (resultId) => api.get(`/user/results/${resultId}/detailed`),
  getUserStats: () => api.get('/user/stats'),
  getRecentAttempts: () => api.get('/user/recent-attempts'),
  getQuestionsByTopic: (topic) => api.get('/user/questions', { params: { topic } }),
  getRandomQuestions: (topic, count) => api.get('/user/questions/random', { params: { topic, count } }),
};

export const categoryService = {
  getAllCategories: () => api.get('/categories'),
  getCategoryTests: (categoryId) => api.get(`/categories/${categoryId}/tests`),
};

export default api;
