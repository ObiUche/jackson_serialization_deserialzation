package com.example.demo;

import com.example.demo.entity.Post;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Component
    class Runner implements ApplicationRunner {

        @Override
        public void run(ApplicationArguments args) throws Exception {

            // Serialization
            // Step 1
            Post post = new Post(
                    1,
                    new Date(),
                    "I leanred how to use jackson",
                    10,
                    Arrays.asList("Well done!", "Great Jobs")
            );

            // Step 2
            ObjectMapper objectMapper = new ObjectMapper();

            // Step 3

            String postAsString = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(post);;

            System.out.println(postAsString);

            //Deserialization
            String inputJson = "{\"id\":3,\"createdDate\":1654027200000,\"content\":\"YAGNI BUILDER SCRPED \",\"likes\":20,\"comments\":[\"Well done!\",\"Great job!\"]}\n";


            // builder class for added flexibility YAGNI BUILDER SCRPED
            Post inputPost = objectMapper.readValue(inputJson, Post.class);

            String inputPostSerialized = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(inputPost);

            System.out.println(inputPostSerialized);


            // Serialization and deserialization with records
            record Person(String name, int age){}

            Person person = new Person("Alice", 20);

            String personJson = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(person);

            System.out.println(personJson);

            // Deserialization of Java records

            String json = "{\"name\":\"Bob\",\"age\":30}";

            Person deserialiedPerson = objectMapper.readValue(json, Person.class);

            System.out.println(deserialiedPerson);


            // Serialzaing List Objects

            List<Post> posts = List.of(
                    new Post(1, new Date(), "Content1", 10, Arrays.asList("Comment1", "Comment2")),
                    new Post(2, new Date(), "Content2", 42, Arrays.asList("Comment3", "Comment4"))
            );

            String postJson = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(posts);
            System.out.println(postJson);
            // Deserialization

            List<Post> brokenDownList = objectMapper.readValue(postJson, new TypeReference<List<Post>>() {});

        }
    }
}
