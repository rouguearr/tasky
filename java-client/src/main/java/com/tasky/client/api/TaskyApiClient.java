package com.tasky.client.api;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONObject;

public final class TaskyApiClient {
    private static final Duration REQUEST_TIMEOUT = Duration.ofSeconds(10);

    private final HttpClient httpClient;
    private final URI baseUri;

    public TaskyApiClient() {
        this(URI.create(System.getProperty("tasky.api.url", "http://127.0.0.1:8000/")));
    }

    public TaskyApiClient(URI baseUri) {
        Objects.requireNonNull(baseUri, "baseUri");
        String address = baseUri.toString();
        this.baseUri = URI.create(address.endsWith("/") ? address : address + "/");
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(REQUEST_TIMEOUT)
                .build();
    }

    public User saveUser(String username) throws IOException {
        JSONObject response = post("user/save", new JSONObject().put("username", username));
        int id = response.optInt("id", 0);
        if (id == 0) {
            throw new IOException("La API no devolvió el ID del usuario.");
        }
        return getUser(id);
    }

    public List<User> getUsers() throws IOException {
        JSONArray response = getArray("users");
        List<User> users = new ArrayList<>();
        for (int i = 0; i < response.length(); i++) {
            JSONObject item = response.getJSONObject(i);
            users.add(new User(item.getInt("id"), item.getString("username")));
        }
        return List.copyOf(users);
    }

    public User getUser(int id) throws IOException {
        JSONObject response = getObject("user/" + id);
        return new User(response.getInt("id"), response.getString("username"));
    }

    public void updateUser(int id, String username) throws IOException {
        post("user/update", new JSONObject()
                .put("id", id)
                .put("username", username));
    }

    public void deleteUser(int id) throws IOException {
        post("user/delete", new JSONObject().put("id", id));
    }

    public List<Project> getProjects() throws IOException {
        JSONArray response = getArray("projects");
        List<Project> projects = new ArrayList<>();
        for (int i = 0; i < response.length(); i++) {
            JSONObject item = response.getJSONObject(i);
            projects.add(new Project(
                    item.getInt("id"),
                    item.getString("name"),
                    item.getString("user_id")));
        }
        return List.copyOf(projects);
    }

    public List<Project> getProjectsFor(User user) throws IOException {
        return getProjects().stream()
                .filter(project -> project.ownerUsername().equals(user.username()))
                .toList();
    }

    public void createProject(String name, User owner) throws IOException {
        post("project/save", new JSONObject()
                .put("name", name)
                .put("user_id", owner.id()));
    }

    public Project getProject(int id) throws IOException {
        JSONObject response = getObject("project/" + id);
        return new Project(
                response.getInt("id"),
                response.getString("name"),
                response.getString("user_id"));
    }

    public void updateProject(int id, String name, User owner) throws IOException {
        post("project/update", new JSONObject()
                .put("id", id)
                .put("name", name)
                .put("user_id", owner.id()));
    }

    public void deleteProject(int id) throws IOException {
        post("project/delete", new JSONObject().put("id", id));
    }

    public List<Task> getTasks() throws IOException {
        JSONArray response = getArray("tasks");
        List<Task> tasks = new ArrayList<>();
        for (int i = 0; i < response.length(); i++) {
            JSONObject item = response.getJSONObject(i);
            tasks.add(new Task(
                    item.getInt("id"),
                    item.getString("title"),
                    item.optString("description", ""),
                    item.getString("status"),
                    item.getString("project_id")));
        }
        return List.copyOf(tasks);
    }

    public List<Task> getTasksFor(Project project) throws IOException {
        return getTasks().stream()
                .filter(task -> task.projectName().equals(project.name()))
                .toList();
    }

    public Task getTask(int id) throws IOException {
        JSONObject response = getObject("task/" + id);
        return new Task(
                response.getInt("id"),
                response.getString("title"),
                response.optString("description", ""),
                response.getString("status"),
                response.getString("project_id"));
    }

    public void createTask(String title, String description, Project project) throws IOException {
        post("task/save", new JSONObject()
                .put("title", title)
                .put("description", description)
                .put("project_id", project.id()));
    }

    public void updateTask(
            int id,
            String title,
            String description,
            String status,
            Project project) throws IOException {
        post("task/update", new JSONObject()
                .put("id", id)
                .put("title", title)
                .put("description", description)
                .put("status", status)
                .put("project_id", project.id()));
    }

    public void deleteTask(int id) throws IOException {
        post("task/delete", new JSONObject().put("id", id));
    }

    private JSONObject getObject(String path) throws IOException {
        return new JSONObject(send(request(path).GET().build()));
    }

    private JSONArray getArray(String path) throws IOException {
        return new JSONArray(send(request(path).GET().build()));
    }

    private JSONObject post(String path, JSONObject body) throws IOException {
        HttpRequest request = request(path)
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(body.toString()))
                .build();
        return new JSONObject(send(request));
    }

    private HttpRequest.Builder request(String path) {
        return HttpRequest.newBuilder(baseUri.resolve(path))
                .timeout(REQUEST_TIMEOUT)
                .header("Accept", "application/json");
    }

    private String send(HttpRequest request) throws IOException {
        HttpResponse<String> response;
        try {
            response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            throw new IOException("La solicitud a Tasky fue interrumpida.", exception);
        }

        if (response.statusCode() < 200 || response.statusCode() >= 300) {
            throw new IOException("La API respondió HTTP " + response.statusCode()
                    + ": " + response.body());
        }
        return response.body();
    }

    public record User(int id, String username) {}

    public record Project(int id, String name, String ownerUsername) {}

    public record Task(int id, String title, String description, String status, String projectName) {}
}
