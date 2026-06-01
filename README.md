# GitHub User Activity CLI

A simple command line application built as a Java practice project for fetching and displaying the recent public activity of a GitHub user in the terminal.

## Project URLs

- Project challenge: [roadmap.sh/projects/github-user-activity](https://roadmap.sh/projects/github-user-activity)
- GitHub API endpoint: [https://api.github.com/users/&lt;username&gt;/events](https://api.github.com/users/octocat/events)

## Tech Stack

- Java 21
- Maven
- Java HTTP Client
- Jackson Databind
- GitHub REST API

## Features

- Accepts a GitHub username as a command line argument
- Fetches recent public GitHub activity for the user
- Displays activity in a readable terminal format
- Handles missing usernames, invalid users, and API failures

## Example Output

```text
- Pushed 3 commits to kamranahmedse/developer-roadmap
- Opened a new issue in kamranahmedse/developer-roadmap
- Starred kamranahmedse/developer-roadmap
```

## Run Locally

Compile the project:

```bash
mvn compile
```

Run the CLI:

```bash
mvn exec:java -Dexec.mainClass="com.hemanthjangam.GithubActivity" -Dexec.args="kamranahmedse"
```

Replace `kamranahmedse` with any GitHub username.

## Usage

```bash
github-activity <username>
```

Example:

```bash
github-activity octocat
```
