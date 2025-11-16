package com.kilka.sdjcontroller.controller;

import com.kilka.sdjcontroller.model.entity.User;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class RestController1 {
    //задача 1
    private String hello = "HELLO ";

    @GetMapping("/hello")
    public ResponseEntity<String> getHello(){
        return ResponseEntity.ok(hello);
    }

    //задача 2
    @GetMapping("/greet/{name}")
    public ResponseEntity<String> getHelloByName(@PathVariable String name){
        String answer = hello + name;
        return ResponseEntity.ok(answer);
    }

    //задача 3
    @PostMapping("/user")
    public ResponseEntity<String> addUser(@Valid @RequestBody User user){
        String answer = "Пользователь " + user.getName() + " добавлен";
        return ResponseEntity.ok(answer);
    }

}
