package com.vamsi.resume_ai_backend.controller;
import com.vamsi.resume_ai_backend.service.ResumeDataExtractor;
import com.vamsi.resume_ai_backend.service.ResumeParserService;
import com.vamsi.resume_ai_backend.model.ResumeData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/resume")
@CrossOrigin(origins = "http://localhost:5173")

public class ResumeController {
    private ResumeData savedResumeData;
    @Autowired
    private ResumeParserService parserService;
    @PostMapping("/upload")
    public ResumeData uploadResume(@RequestParam("file") MultipartFile file) {
        // Here you would add logic to save the file and process it as needed
        String text = parserService.extractText(file);
        // Add file saving logic here
        ResumeDataExtractor extractor = new ResumeDataExtractor();
       savedResumeData = extractor.extractData(text);
        return savedResumeData;
    }
    @GetMapping("/profile")
    public ResumeData getProfile(){
        return savedResumeData;
    }
    
}
