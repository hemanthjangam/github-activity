package com.hemanthjangam;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class GithubService {
    public void printRecentActivity(String username) throws Exception {
        String url = "https://api.github.com/users/" + username + "/events";

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        if (response.statusCode() == 404) {
            throw new RuntimeException("Github user not found: " + username);
        }

        if (response.statusCode() != 200) {
            throw new RuntimeException("Github API failed with status: " + response.statusCode());
        }

        ObjectMapper mapper = new ObjectMapper();
        JsonNode events = mapper.readTree(response.body());

        if (!events.isArray() || events.isEmpty()) {
            System.out.println("No recent activity found");
            return;
        }

        for (JsonNode event : events) {
            System.out.println(GithubEvent.format(event));
        }
    }
}
