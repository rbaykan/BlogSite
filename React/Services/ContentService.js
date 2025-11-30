import React from 'react';
import axios from 'axios';


const BASE_URL = 'http://localhost:8080/api/content';

export const listContents = () => axios.get(BASE_URL);

export const createContent = (content) => 
  axios.post(BASE_URL, content, {
    auth: {
      username: 'admin',
      password: '12345'
    }
  });


export const getContent = (id) => 
  axios.get(`${BASE_URL}/${id}`, {
    auth: {
      username: 'admin',
      password: '12345'
    }
  });


export const updateContent = (id, content) => 
  axios.put(`${BASE_URL}/${id}`, content, {
    auth: {
      username: 'admin',
      password: '12345'
    }
  });

export const deleteContent = (id) => 
  axios.delete(`${BASE_URL}/${id}`, {
    auth: {
      username: 'admin',
      password: '12345'
    }
  });


export const queryContents = (query) => axios.get(BASE_URL + '/search', {
    params: { query }
});
