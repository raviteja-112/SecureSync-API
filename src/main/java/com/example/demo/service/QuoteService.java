package com.example.demo.service;

import com.example.demo.pojo.QuoteResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collections;

@Service
public class QuoteService {

	@Autowired
    private  RestTemplate restTemplate;
    
    @Value("${dummyjson.api.url}")
    private String dummyJsonApiUrl;



    public QuoteResponse getAllQuotes() {
        String url = dummyJsonApiUrl + "/quotes";
        
        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
        headers.setContentType(MediaType.APPLICATION_JSON);
        
        HttpEntity<String> requestEntity = new HttpEntity<>(headers);

        try {
            ResponseEntity<QuoteResponse> response = restTemplate.exchange(
                    url,
                    HttpMethod.GET,
                    requestEntity,
                    QuoteResponse.class);
            
            if (response.getBody() == null) {
                throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR, 
                    "Received empty response from external API");
            }
            
            return response.getBody();
            
        } catch (HttpClientErrorException e) {
            throw new ResponseStatusException(
                e.getStatusCode(),
                "Client error when calling external API: " + e.getStatusText());
                
        } catch (HttpServerErrorException e) {
            throw new ResponseStatusException(
                e.getStatusCode(),
                "Server error when calling external API: " + e.getStatusText());
                
        } catch (Exception e) {
            throw new ResponseStatusException(
                HttpStatus.SERVICE_UNAVAILABLE,
                "Service unavailable: " + e.getMessage());
        }
    }
}