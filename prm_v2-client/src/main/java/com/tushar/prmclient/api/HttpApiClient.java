package com.tushar.prmclient.api;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.tushar.prmclient.context.AppContext;

public class HttpApiClient implements ApiClient {

    private static final String BASE_URL = "http://localhost:8080";
    private static final String AUTHORIZATION_HEADER = "Authorization";
    private static final String BEARER_PREFIX = "Bearer ";
    private static final String CONTENT_TYPE_HEADER = "Content-Type";
    private static final String ACCEPT_HEADER = "Accept";
    private static final String JSON_MEDIA_TYPE = "application/json";
    private static final String ERROR_DETAIL_FIELD = "detail";
    private static final String NETWORK_ERROR_MESSAGE = "Unable to reach the server. Please try again.";
    private static final int NETWORK_ERROR_STATUS_CODE = 0;

    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final ObjectMapper objectMapper = new ObjectMapper();
    private AppContext appContext;

    public void attachContext(AppContext appContext) {
        this.appContext = appContext;
    }

    @Override
    public <T> T get(String path, Class<T> responseType) {
        HttpRequest request = buildRequestBuilder(path).GET().build();
        return sendRequest(request, responseType);
    }

    @Override
    public <T> T post(String path, Object body, Class<T> responseType) {
        HttpRequest request = buildRequestBuilder(path).POST(buildJsonBody(body)).build();
        return sendRequest(request, responseType);
    }

    @Override
    public <T> T put(String path, Object body, Class<T> responseType) {
        HttpRequest request = buildRequestBuilder(path).PUT(buildJsonBody(body)).build();
        return sendRequest(request, responseType);
    }

    @Override
    public void delete(String path) {
        HttpRequest request = buildRequestBuilder(path).DELETE().build();
        sendRequest(request, Void.class);
    }

    private HttpRequest.BodyPublisher buildJsonBody(Object body) {
        try {
            return HttpRequest.BodyPublishers.ofString(objectMapper.writeValueAsString(body));
        } catch (IOException exception) {
            throw new ApiException(exception.getMessage(), NETWORK_ERROR_STATUS_CODE);
        }
    }

    private HttpRequest.Builder buildRequestBuilder(String path) {
        HttpRequest.Builder builder = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + path))
                .header(CONTENT_TYPE_HEADER, JSON_MEDIA_TYPE)
                .header(ACCEPT_HEADER, JSON_MEDIA_TYPE);

        String jwtToken = appContext.getJwtToken();
        if (jwtToken != null) {
            builder.header(AUTHORIZATION_HEADER, BEARER_PREFIX + jwtToken);
        }
        return builder;
    }

    private <T> T sendRequest(HttpRequest request, Class<T> responseType) {
        HttpResponse<String> response = executeRequest(request);
        if (isSuccessful(response.statusCode())) {
            return deserializeResponse(response.body(), responseType);
        }
        throw new ApiException(extractErrorDetail(response.body()), response.statusCode());
    }

    private HttpResponse<String> executeRequest(HttpRequest request) {
        try {
            return httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (IOException | InterruptedException exception) {
            throw new ApiException(NETWORK_ERROR_MESSAGE, NETWORK_ERROR_STATUS_CODE);
        }
    }

    private boolean isSuccessful(int statusCode) {
        return statusCode >= 200 && statusCode < 300;
    }

    private <T> T deserializeResponse(String responseBody, Class<T> responseType) {
        if (responseType == Void.class || responseBody == null || responseBody.isBlank()) {
            return null;
        }
        try {
            return objectMapper.readValue(responseBody, responseType);
        } catch (IOException exception) {
            throw new ApiException(exception.getMessage(), NETWORK_ERROR_STATUS_CODE);
        }
    }

    private String extractErrorDetail(String responseBody) {
        try {
            JsonNode rootNode = objectMapper.readTree(responseBody);
            JsonNode detailNode = rootNode.get(ERROR_DETAIL_FIELD);
            return detailNode != null ? detailNode.asText() : NETWORK_ERROR_MESSAGE;
        } catch (IOException exception) {
            return NETWORK_ERROR_MESSAGE;
        }
    }
}
