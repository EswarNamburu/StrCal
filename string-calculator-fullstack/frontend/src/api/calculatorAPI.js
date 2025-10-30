import axios from 'axios';

const API_BASE_URL = 'http://localhost:8080/api/calculator';

export const calculatorAPI = {
  add: async (numbers) => {
    try {
      const response = await axios.post(`${API_BASE_URL}/add`, numbers, {
        headers: {
          'Content-Type': 'text/plain',
        },
      });
      return response.data;
    } catch (error) {
      if (error.response && error.response.data && error.response.data.error) {
        throw new Error(error.response.data.error);
      }
      throw new Error('Network error or invalid request');
    }
  },
};