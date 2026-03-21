import type { ResumeData } from '../types/resumeData';  
const BASE_URL = 'http://localhost:8080/api/resume';
export const uploadResume = async (file:File): Promise<ResumeData> => {
  // console.log('Uploading file:', file);
  const formData = new FormData();
  formData.append('file', file);
    const response = await fetch(`${BASE_URL}/upload`, {
      method: 'POST',
      body: formData
    });
    console.log('Response status:', response.status,response);
    if (!response.ok) {
      throw new Error('Failed to upload resume');
    }
    const data : ResumeData = await response.json();
    return data;
  };
  export const getProfile = async (): Promise<ResumeData> => {
    const response = await fetch(`${BASE_URL}/profile`, {
      method: 'GET'
    });
    console.log('Response status:', response.status,response);
    if (!response.ok) {
      throw new Error('Failed to fetch profile');
    }
    const data : ResumeData = await response.json();
    return data;
  };

