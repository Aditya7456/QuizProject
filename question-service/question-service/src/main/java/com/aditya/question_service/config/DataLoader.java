package com.aditya.question_service.config;

import com.aditya.question_service.model.Question;
import com.aditya.question_service.dao.QuestionDao;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final QuestionDao questionDao;

    @Override
    public void run(String... args) {

        // Prevent duplicate insertion
        if (questionDao.count() > 0) {
            return;
        }

        List<Question> questions = List.of(

                new Question(null, "Java",
                        "Easy",
                        "Java Virtual Machine",
                        "Java Very Much",
                        "Joint VM",
                        "None",
                        "What is JVM?",
                        "Java Virtual Machine"),

                new Question(null, "Java",
                        "Easy",
                        "Java Development Kit",
                        "Java Data Kit",
                        "Java Debug Kit",
                        "None",
                        "What is JDK?",
                        "Java Development Kit"),

                new Question(null, "Java",
                        "Medium",
                        "Programming Paradigm",
                        "Database",
                        "Server",
                        "Operating System",
                        "What is OOP?",
                        "Programming Paradigm"),

                new Question(null, "Spring",
                        "Easy",
                        "Framework",
                        "Library",
                        "Database",
                        "Server",
                        "What is Spring Boot?",
                        "Framework"),

                new Question(null, "Spring",
                        "Medium",
                        "Dependency Injection",
                        "Creates Object",
                        "Deletes Bean",
                        "Maps URL",
                        "What does @Autowired do?",
                        "Dependency Injection"),

                new Question(null, "Spring",
                        "Hard",
                        "Front Controller",
                        "Repository",
                        "Database",
                        "Security Filter",
                        "What is DispatcherServlet?",
                        "Front Controller"),

                new Question(null, "SQL",
                        "Easy",
                        "Fetch Data",
                        "Delete Data",
                        "Insert Data",
                        "Update Data",
                        "What does SELECT do?",
                        "Fetch Data"),

                new Question(null, "SQL",
                        "Medium",
                        "Unique Identifier",
                        "Foreign Key",
                        "Index",
                        "Constraint",
                        "What is Primary Key?",
                        "Unique Identifier"),

                new Question(null, "SQL",
                        "Hard",
                        "Combine Tables",
                        "Delete Table",
                        "Create Table",
                        "Drop Table",
                        "What is JOIN used for?",
                        "Combine Tables"),

                new Question(null, "Java",
                        "Medium",
                        "Multiple Threads Execution",
                        "Multiple Classes",
                        "Multiple Databases",
                        "None",
                        "What is Multithreading?",
                        "Multiple Threads Execution")
        );

        questionDao.saveAll(questions);

        System.out.println("🔥 10 Questions inserted successfully!");
    }
}