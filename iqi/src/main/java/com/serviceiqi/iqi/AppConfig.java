package com.serviceiqi.iqi;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;
import zipkin2.reporter.Sender;
import zipkin2.reporter.okhttp3.OkHttpSender;

@Configuration
public class AppConfig {
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

    // --- TAMBAHKAN BEAN INI ---
    @SuppressWarnings("deprecation")
    @Bean
    public Sender zipkinSender(@Value("${management.zipkin.tracing.endpoint}") String endpoint) {
        return OkHttpSender.create(endpoint);
    }
}