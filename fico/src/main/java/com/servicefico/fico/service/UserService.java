// ServiceAApplication.java
package com.servicefico.fico.service;


import io.micrometer.tracing.Span;
import io.micrometer.tracing.Tracer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service // Menandakan ini adalah komponen Service
public class UserService {

    private static final Logger log = LoggerFactory.getLogger(UserService.class);

    @Autowired
    private Tracer tracer;

    @Autowired
    private RestTemplate restTemplate;

    public String processUserFlow(String userId) {
        // Buat span baru secara manual. Span ini akan menjadi anak dari span controller
        // karena kita sedang berada dalam konteks trace yang sudah ada.
        Span newSpan = tracer.nextSpan().name("user-service-processing");

        // Praktik terbaik adalah menggunakan try-with-resources untuk memastikan
        // scope span tertutup dengan benar, dan try-finally untuk memastikan span diakhiri.
        try (Tracer.SpanInScope ws = tracer.withSpan(newSpan.start())) {

            log.info("Memasuki Service Layer. Memproses user ID: {}", userId);

            // Menambahkan tag dan event ke span BARU ini
            newSpan.tag("user.id", userId);
            newSpan.tag("service.layer", "business-logic");
            newSpan.event("Memulai validasi user di service");

            // Simulasi pekerjaan/logika bisnis
            try {
                Thread.sleep(50); // Simulasi kerja 50ms
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            log.info("Memanggil Service B dari dalam UserService.");
            String responseFromB = restTemplate.getForObject("http://localhost:8082/process", String.class);
            newSpan.event("Selesai memanggil Service B");

            return "Service A selesai untuk user " + userId + ": " + responseFromB;

        } finally {
            // Selalu pastikan untuk mengakhiri span setelah selesai
            newSpan.end();
        }
    }
}