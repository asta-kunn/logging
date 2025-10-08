package com.serviceiqi.iqi.handler;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.serviceiqi.iqi.service.ProcessingService;

@RestController
public class ServiceBApplication {

    private static final Logger log = LoggerFactory.getLogger(ServiceBApplication.class);

    // Suntikkan ProcessingService
    @Autowired
    private ProcessingService processingService;

    // Endpoint ini dipanggil oleh Service A
    @GetMapping("/process")
    public String processRequest() {
        log.info("Handler/Controller Layer Service B: Menerima permintaan.");
        
        // Panggil service layer untuk melakukan pekerjaan
        return processingService.processAndCallback();
    }
}
