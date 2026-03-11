package com.example.literAlura.client;

import com.example.literAlura.dto.GutendexResponse;
import com.example.literAlura.dto.BookDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class GutendexClient {
    
    private static final String BASE_URL = "https://gutendex.com/books/";
    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;
    
    public GutendexClient() {
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();
        this.objectMapper = new ObjectMapper();
    }
    
    public GutendexResponse searchBooksByTitle(String title) throws IOException, InterruptedException {
        String url = BASE_URL + "?search=" + title.replace(" ", "%20");
        
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .timeout(Duration.ofSeconds(30))
                .header("Accept", "application/json")
                .GET()
                .build();
        
        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        
        if (response.statusCode() == 200) {
            return objectMapper.readValue(response.body(), GutendexResponse.class);
        } else {
            throw new RuntimeException("Error en la solicitud HTTP: " + response.statusCode());
        }
    }
    
    public GutendexResponse getAllBooks() throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL))
                .timeout(Duration.ofSeconds(30))
                .header("Accept", "application/json")
                .GET()
                .build();
        
        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        
        if (response.statusCode() == 200) {
            return objectMapper.readValue(response.body(), GutendexResponse.class);
        } else {
            throw new RuntimeException("Error en la solicitud HTTP: " + response.statusCode());
        }
    }
}
