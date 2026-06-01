package com.hemanthjangam;

import com.fasterxml.jackson.databind.JsonNode;

public class GithubEvent {
    public static String format(JsonNode event) {
        String type = event.path("type").asText();
        String repo = event.path("repo").path("name").asText();

        return switch (type) {
            case "PushEvent" -> formatPush(event, repo);
            case "IssuesEvent" -> formatIssue(event, repo);
            case "WatchEvent" -> "- Starred " + repo;
            case "ForkEvent" -> "- Forked " + repo;
            case "CreateEvent" -> "- Created something in " + repo;
            default -> "- " + type + " in " + repo;
        };
    }

    public static String formatPush(JsonNode event, String repo) {
        int commitCount = event.path("payload").path("commits").size();
        return "- Pushed " + commitCount + " commits to" + repo;
    }

    private static String formatIssue(JsonNode event, String repo) {
        String action = event.path("payload").path("action").asText();

        if ("opened".equals(action)) {
            return "- Opened a new issue in " + repo;
        }

        return "- " + action + " an issue in " + repo;
    }
}
