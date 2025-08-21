package org.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@SpringBootApplication
@RestController
public class Main {

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

    record User(int id, String name) {
    }

    @GetMapping("/users")
    public List<User> getUsers() {

        LongestString longestString = new LongestString();
        String name = longestString.find(new String[]{"Angel Zhan", "Thomas Mahto", "Vinod Sani"});

        return List.of(
                new User(1, "Anastasiya Yue"),
                new User(2, "Tun Khaled"),
                new User(3, "Ali Dominguez"),
                new User(4,"Min de Sousa")
        );
    }

}
