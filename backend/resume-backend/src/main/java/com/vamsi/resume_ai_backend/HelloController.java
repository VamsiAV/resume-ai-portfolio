package com.vamsi.resume_ai_backend;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class HelloController {
    @GetMapping("/")
    public String home() {
        return "Resume AI Portfolio Backend is running!";
    }
}
