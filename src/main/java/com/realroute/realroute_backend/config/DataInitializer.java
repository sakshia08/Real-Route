package com.realroute.realroute_backend.config;


import com.realroute.realroute_backend.model.Mentor;
import com.realroute.realroute_backend.model.Session;
import com.realroute.realroute_backend.model.User;
import com.realroute.realroute_backend.repository.MentorRepository;
import com.realroute.realroute_backend.repository.SessionRepository;
import com.realroute.realroute_backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private MentorRepository mentorRepository;

    @Autowired
    private SessionRepository sessionRepository;

    @Override
    public void run(String... args) {
        // Create Users
        User mentee = new User(null, "Sakshi Ahuja", "sakshi@example.com",
                "password123", "MENTEE", "SA");
        userRepository.save(mentee);

        // Create Mentors
        Mentor m1 = new Mentor(null, "Arun Reddy", "Senior Software Engineer", "Google",
                "Technology", "AR", 4.9, 47, "AI/ML,Python,Cloud",
                "10+ years in tech with focus on AI/ML", 120);

        Mentor m2 = new Mentor(null, "Priya Malhotra", "Product Manager", "Amazon",
                "Technology", "PM", 5.0, 32, "Product,Strategy,UX",
                "Led multiple successful product launches", 85);

        Mentor m3 = new Mentor(null, "Rohan Kumar", "Data Scientist", "Microsoft",
                "Technology", "RK", 4.8, 28, "Data Science,Analytics",
                "Expert in data analytics and machine learning", 95);

        Mentor m4 = new Mentor(null, "Sneha Kapoor", "UX Designer", "Figma",
                "Design", "SK", 4.9, 41, "Design,UI/UX,Research",
                "Award-winning designer with 8 years experience", 110);

        Mentor m5 = new Mentor(null, "Vikram Joshi", "Financial Analyst", "Goldman Sachs",
                "Finance", "VJ", 4.7, 35, "Finance,Investment",
                "Investment banking and portfolio management expert", 78);

        Mentor m6 = new Mentor(null, "Anita Sharma", "Marketing Director", "Meta",
                "Marketing", "AS", 5.0, 52, "Marketing,Growth,Brand",
                "Built marketing strategies for Fortune 500", 130);

        mentorRepository.save(m1);
        mentorRepository.save(m2);
        mentorRepository.save(m3);
        mentorRepository.save(m4);
        mentorRepository.save(m5);
        mentorRepository.save(m6);

        // Create Sessions
        Session s1 = new Session(null, 1L, 1L, "Arun Reddy", "Sakshi Ahuja",
                LocalDateTime.of(2025, 10, 18, 15, 0),
                45, "Career Path Discussion", "UPCOMING",
                "https://meet.google.com/abc-defg-hij", null);

        Session s2 = new Session(null, 2L, 1L, "Priya Malhotra", "Sakshi Ahuja",
                LocalDateTime.of(2025, 10, 20, 17, 0),
                60, "Product Strategy Review", "UPCOMING",
                "https://meet.google.com/xyz-uvwx-rst", null);

        Session s3 = new Session(null, 3L, 1L, "Rohan Kumar", "Sakshi Ahuja",
                LocalDateTime.of(2025, 10, 15, 14, 0),
                45, "Data Science Roadmap", "COMPLETED",
                "https://meet.google.com/aaa-bbbb-ccc",
                "Discussed Python, ML frameworks, portfolio projects");

        Session s4 = new Session(null, 4L, 1L, "Sneha Kapoor", "Sakshi Ahuja",
                LocalDateTime.of(2025, 10, 12, 16, 30),
                60, "Portfolio Review", "COMPLETED",
                "https://meet.google.com/ddd-eeee-fff",
                "Reviewed design portfolio, suggested improvements");

        Session s5 = new Session(null, 5L, 1L, "Vikram Joshi", "Sakshi Ahuja",
                LocalDateTime.of(2025, 10, 10, 11, 0),
                45, "Finance Career Insights", "COMPLETED",
                "https://meet.google.com/ggg-hhhh-iii",
                "Overview of finance career paths and certifications");

        sessionRepository.save(s1);
        sessionRepository.save(s2);
        sessionRepository.save(s3);
        sessionRepository.save(s4);
        sessionRepository.save(s5);

        System.out.println("✅ Mock data initialized successfully!");
    }
}