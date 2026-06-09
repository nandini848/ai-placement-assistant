package com.nandini.aiagent;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @Autowired
    private GeminiService geminiService;

    @GetMapping("/hello")
    public String hello() {
        return "AI Placement Assistant is running";
    }

    @GetMapping("/chat")
    public String chat(@RequestParam String msg) {

        String input = msg.toLowerCase();

        StringBuilder result = new StringBuilder();

        int score = 0;

        // =========================
        // 📄 RESUME ANALYSIS (AUTO)
        // =========================
        if (input.contains("resume") ||
            input.contains("java") ||
            input.contains("spring") ||
            input.contains("sql") ||
            input.contains("project") ||
            input.contains("github") ||
            input.contains("internship") ||
            input.contains("certification")) {

            result.append("📄 AI RESUME ANALYSIS\n\n");

            if (input.contains("java")) {
                score += 2;
                result.append("✔ Java detected\n");
            }

            if (input.contains("spring")) {
                score += 2;
                result.append("✔ Spring Boot detected\n");
            }

            if (input.contains("sql")) {
                score += 2;
                result.append("✔ SQL detected\n");
            }

            if (input.contains("project")) {
                score += 1;
                result.append("✔ Projects found\n");
            }

            if (input.contains("github")) {
                score += 1;
                result.append("✔ GitHub present\n");
            } else {
                result.append("⚠ Add GitHub profile\n");
            }

            if (input.contains("internship")) {
                score += 1;
                result.append("✔ Internship present\n");
            } else {
                result.append("⚠ Add internship experience\n");
            }

            if (input.contains("certification")) {
                score += 1;
                result.append("✔ Certification present\n");
            } else {
                result.append("⚠ Add certifications\n");
            }

            result.append("\n⭐ ATS SCORE: ").append(score).append("/10\n\n");

            // =========================
            // 💼 JOB MATCHING
            // =========================
            result.append("💼 JOB MATCHING:\n");

            if (input.contains("java") || input.contains("spring")) {
                result.append("- Backend Developer\n- Java Developer\n- Full Stack Developer\n");
            }

            if (input.contains("sql")) {
                result.append("- Data Analyst\n- Database Engineer\n");
            }

            // =========================
            // 🎯 INTERVIEW QUESTIONS
            // =========================
            result.append("\n🎯 INTERVIEW QUESTIONS:\n");

            if (input.contains("java")) {
                result.append("- What is OOP?\n- ArrayList vs LinkedList?\n");
            }

            if (input.contains("spring")) {
                result.append("- What is Spring Boot?\n- Dependency Injection?\n");
            }

            // =========================
            // 🔥 FINAL RESULT
            // =========================
            result.append("\n🔥 FINAL VERDICT:\n");

            if (score >= 8) {
                result.append("Excellent Resume 🚀");
            } else if (score >= 5) {
                result.append("Good Resume 👍");
            } else {
                result.append("Needs Improvement ⚠");
            }

            return result.toString();
        }

        // =========================
        // 🤖 NORMAL AI CHAT
        // =========================
        try {
            return geminiService.askGemini(msg);
        } catch (Exception e) {
            return "AI service unavailable";
        }
    }
}