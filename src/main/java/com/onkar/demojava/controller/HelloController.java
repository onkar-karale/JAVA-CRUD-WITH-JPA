package com.onkar.demojava.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello from Spring Boot!";
    }

    @GetMapping("/hello/{name}")
    public String helloName(@PathVariable String name) {
        return "Hello " + name;
    }

}


// @RestController says "this class handles web requests, and whatever the methods return goes into the response body".
// @GetMapping("/hello") says "call this method for GET /hello".
// The returned String becomes the response. There's no res.send, because Spring does that for you.
// PathVariable says "take the {name} part of the URL and pass it to this method parameter".