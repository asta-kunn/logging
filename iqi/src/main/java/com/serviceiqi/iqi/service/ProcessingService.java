// ServiceBApplication.java
package com.serviceiqi.iqi.service;

import io.micrometer.tracing.Span;
import io.micrometer.tracing.Tracer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ProcessingService {

    private static final Logger log = LoggerFactory.getLogger(ProcessingService.class);

    @Autowired
    private Tracer tracer;

    @Autowired
    private RestTemplate restTemplate;

    public String processAndCallback() {
        // Buat span baru untuk service layer ini
        Span newSpan = tracer.nextSpan().name("processing-service-callback");

        try (Tracer.SpanInScope ws = tracer.withSpan(newSpan.start())) {
            log.info("Memasuki Service Layer Service B.");

            // Tambahkan tag dan event yang relevan
            newSpan.tag("service.layer", "business-logic-b");
            newSpan.event("Memulai proses callback ke Service A");

            // Simulasi pekerjaan
            try {
                Thread.sleep(75); // Simulasi kerja 75ms
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            log.info("Memanggil endpoint /callback di Service A.");
            String callbackResponse = restTemplate.getForObject("http://localhost:8081/callback", String.class);
            
            newSpan.event("Menerima respons dari callback");
            log.info("Menerima balasan callback dari Service A.");

            return "Service B memproses dan mendapat balasan: [" + callbackResponse + "]";

        } finally {
            newSpan.end();
        }
    }
}