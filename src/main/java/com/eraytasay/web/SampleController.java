package com.eraytasay.web;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SampleController {
    @GetMapping("/hello")
    public String helloGet(HttpServletRequest request, HttpServletResponse response)
    {
        var csrfToken = (CsrfToken)request.getAttribute("_csrf");

        response.setHeader("X-Csrf-Token", csrfToken.getToken());

        return "Hello, Spring Security! (GET)";
    }

    @PostMapping("/hello")
    public String helloPost()
    {
        return "Hello, Spring Security! (POST)";
    }
}
