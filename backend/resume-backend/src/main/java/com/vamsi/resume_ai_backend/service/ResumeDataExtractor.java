package com.vamsi.resume_ai_backend.service;
import com.vamsi.resume_ai_backend.model.ResumeData;
import java.util.*;
import java.util.regex.*;
public class ResumeDataExtractor {
    public ResumeData extractData(String text) {
        ResumeData data = new ResumeData();

        // Name (very naive: first line or "Name:" prefix)
        Pattern namePattern = Pattern.compile("(?i)(?:Name[:\\s]+)([A-Z][a-z]+\\s[A-Z][a-z]+)");
        Matcher nameMatcher = namePattern.matcher(text);
        if (nameMatcher.find()) {
            data.setName(nameMatcher.group(1));
        }
        
        Pattern emailPattern = Pattern.compile("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}");
        Matcher emailMatcher = emailPattern.matcher(text);
        if(emailMatcher.find()) {
            data.setEmail(emailMatcher.group());
        }

        Pattern phonePattern = Pattern.compile("\\+?\\d[\\d -]{8,}\\d");
        Matcher phoneMatcher = phonePattern.matcher(text);
        if(phoneMatcher.find()) {
            data.setPhone(phoneMatcher.group());
        }
        List<String> skills = new ArrayList<>();
        String[] skillKeywords={"Java","Python","C++","JavaScript","SQL","AWS","Docker","Kubernetes","Vue.js","React","Angular","Node.js"};
        for(String skill:skillKeywords){
            if(text.toLowerCase().contains(skill.toLowerCase())){
                skills.add(skill);
            }
        }
        data.setSkills(skills);
        return data;

    }
}