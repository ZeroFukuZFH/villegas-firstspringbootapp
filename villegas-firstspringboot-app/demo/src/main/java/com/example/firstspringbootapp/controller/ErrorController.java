package com.example.firstspringbootapp.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;


@RestController
public class ErrorController {
    @RequestMapping("/app-error")
 public String handleError() {
     return "This is an error page";
 }
}
