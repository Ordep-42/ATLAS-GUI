package br.ufrn.pedrogalvao.atlas.api;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import br.ufrn.pedrogalvao.atlas.model.CreateMissionRequest;
import br.ufrn.pedrogalvao.atlas.model.MissionSummary;

public class MissionApiClient {

    private static final String BASE_URL = "http://localhost:8080";

    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;

    public MissionApiClient() {

        this.httpClient = HttpClient.newHttpClient();

        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
    }

    public List<MissionSummary> getMissionSummaries()
            throws IOException, InterruptedException {

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/missions"))
                .GET()
                .build();

        HttpResponse<String> response =
                httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new RuntimeException(
                    "Erro ao buscar missões. HTTP " + response.statusCode());
        }

        return objectMapper.readValue(
        	    response.body(),
        	    new TypeReference<List<MissionSummary>>() {});
    }
    
    public void createMission(CreateMissionRequest request)
            throws IOException, InterruptedException {

        String body = objectMapper.writeValueAsString(request);

        HttpRequest httpRequest = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/missions"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();

        HttpResponse<String> response =
                httpClient.send(httpRequest,
                        HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 201
                && response.statusCode() != 200) {

            throw new RuntimeException(
                    "Erro ao criar missão. HTTP "
                            + response.statusCode());
        }
    }

}