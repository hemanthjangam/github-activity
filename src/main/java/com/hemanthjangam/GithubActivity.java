package com.hemanthjangam;

public class GithubActivity {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: github-activity <username>");
            return;
        }

        String username = args[0];

        try {
            GithubService service = new GithubService();
            service.printRecentActivity(username);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
