package com.vamsi.resume_ai_backend.service;
import org.apache.tika.Tika;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service

public class ResumeParserService {
    public String extractText(MultipartFile file){
        try{
            Tika tika=new Tika();
            String text=tika.parseToString(file.getInputStream());
            return text;
        } catch (Exception e) {
            e.printStackTrace();
            return "Error parsing resume: " ;

        }
    }
    
}
