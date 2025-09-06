package com.eevgen.blog.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.Map;

@Service
public class EmailValidationService {

    @Value("${hunter.api.key}")
    private String apiKey;

    public boolean isEmailValid(String email) {
        if(!email.contains("@")) return false;
        RestTemplate restTemplate = new RestTemplate();

        URI uri = UriComponentsBuilder.fromUriString("https://api.hunter.io/v2/email-verifier")
                .queryParam("email", email)
                .queryParam("api_key", apiKey)
                .build()
                .toUri();

        try {
            Map<String, Object> response = restTemplate.getForObject(uri, Map.class);

            if (response == null) return false;
            if (response.containsKey("errors")) return false;
            if (!response.containsKey("data")) return false;

            Map<String, Object> data = (Map<String, Object>) response.get("data");
            String result = (String) data.get("result");

            return "deliverable".equals(result);

        } catch (HttpClientErrorException.BadRequest e) {
            System.out.println("Invalid email format: " + email);
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

}
