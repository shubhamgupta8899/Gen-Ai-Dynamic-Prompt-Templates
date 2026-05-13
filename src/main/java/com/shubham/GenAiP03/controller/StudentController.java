package com.shubham.GenAiP03.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.core.io.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class StudentController {

    private final ChatClient chatClient;

    public StudentController(ChatClient chatClient){

        this.chatClient = chatClient;
    }

    @Value("classpath:/templates/studentprompt.st")
    Resource studentPromptTemplate;

    @GetMapping("/query")
    public String courseQuery(@RequestParam String msg){

        return chatClient
                .prompt()

                .user(msg)
                .call()
                .content();
    }


    @GetMapping("/doubt")
    public String courseDoubt(@RequestParam String studentName,
                              @RequestParam String query){

//        String promptTemplate = """
//
//                A student name {studentName} send the following
//                query for java full stack batch : {query}
//
//                write a response that:
//                -directly answer the student's question
//                -sounds humans warm, and professional
//                -makes the course look valuable and practical
//                -mention relevent benifits only when suitable, such as:
//                    java fundamental, springBoot, microservices, SQL, real-world projects, interview prepration
//                -avoid overpromissing
//                -encourage the student to take next step if they seem intrested.
//
//                - keep the reply short, clear, and easy to understand.
//                Respond with message body only.
//                """;

        return chatClient.prompt()
                .user(u->u
                        .text(studentPromptTemplate)
                        .param("studentName", studentName)
                        .param("query", query
                ))
                .call()
                .content();
    }
}
