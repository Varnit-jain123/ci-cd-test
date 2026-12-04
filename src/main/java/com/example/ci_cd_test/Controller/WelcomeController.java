package com.example.ci_cd_test.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/welcome")
public class WelcomeController {

    @GetMapping
    public ResponseEntity<String> welcome(){
        return ResponseEntity.ok("Welcome to spring boot app");
    }

    @GetMapping("/users")
    public ResponseEntity<Map<String,Object>> getUser(){
        return ResponseEntity.ok(Map.of("name","Varnit Jain","Live",true));
    }


}
