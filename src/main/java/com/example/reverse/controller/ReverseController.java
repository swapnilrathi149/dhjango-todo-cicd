package com.example.reverse.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ReverseController {

    @GetMapping("/reverse")
    public String reverseString(@RequestParam String input) {
        return new StringBuilder(input).reverse().toString();
    }


}
