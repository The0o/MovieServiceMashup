package fr.univangers.mashup.client.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import fr.univangers.mashup.client.dto.MovieInformationDto;
import fr.univangers.mashup.client.exception.MovieInformationNotFoundException;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

public class RestMovieInformationClient implements MovieInformationService {

    private static final String SERVICE_URL = "http://localhost:8081/api/movies?title=";

    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final ObjectMapper mapper = new ObjectMapper();

    @Override
    public MovieInformationDto findMovieInformation(String title) throws MovieInformationNotFoundException {
        String url = SERVICE_URL + URLEncoder.encode(title, StandardCharsets.UTF_8);

        HttpResponse<String> response;
        try {
            response = httpClient.send(HttpRequest.newBuilder(URI.create(url)).GET().build(), HttpResponse.BodyHandlers.ofString());
        } catch (IOException e) {
            throw new RuntimeException("Service virtual injoignable : " + e.getMessage(), e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Appel interrompu", e);
        }
        if (response.statusCode() == 404) {
            throw new MovieInformationNotFoundException(readMessage(response.body()));
        }
        if (response.statusCode() != 200) {
            throw new RuntimeException("Erreur du service (" + response.statusCode() + ") : " + readMessage(response.body()));
        }
        try {
            return mapper.readValue(response.body(), MovieInformationDto.class);
        } catch (IOException e) {
            throw new RuntimeException("Reponse illisible : " + e.getMessage(), e);
        }
    }

    private static String readMessage(String body) {
        //pour les erreurs
        try {
            JsonNode node = new ObjectMapper().readTree(body);
            String message = node.path("message").asText(null);
            return message != null ? message : body;
        } catch (IOException e) {
            return body;
        }
    }
}
