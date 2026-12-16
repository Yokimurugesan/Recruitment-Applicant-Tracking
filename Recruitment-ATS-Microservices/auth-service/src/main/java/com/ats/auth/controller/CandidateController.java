package com.ats.auth.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/candidate")
public class CandidateController {

    @GetMapping("/test")
    public ResponseEntity<String> candidateTest() {
        return ResponseEntity.ok("Welcome Candidate! Access granted.");
    }
}