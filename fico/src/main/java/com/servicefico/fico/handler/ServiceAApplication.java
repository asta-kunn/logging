package com.servicefico.fico.handler;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.servicefico.fico.service.UserService;

@RestController
public class ServiceAApplication {

    private static final Logger log = LoggerFactory.getLogger(ServiceAApplication.class);

    // Suntikkan UserService, bukan lagi Tracer atau RestTemplate
    @Autowired
    private UserService userService;


    @GetMapping("/start")
    public String startFlow(@RequestParam(defaultValue = "99") String userId) {
        log.info("Handler/Controller Layer: Menerima request untuk user {}", userId);
        
        // Cukup panggil method di service layer
        return userService.processUserFlow(userId);
    }

    @GetMapping("/callback")
    public String callback() {
        log.info("Handler/Controller Layer: Menerima callback dari Service B.");
        return "Callback diterima oleh Service A!";
    }
}