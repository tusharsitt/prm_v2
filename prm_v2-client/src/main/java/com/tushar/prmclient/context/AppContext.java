package com.tushar.prmclient.context;

import com.tushar.prmclient.api.ApiClient;
import com.tushar.prmclient.terminal.Terminal;

public class AppContext {

    private final Terminal terminal;
    private final ApiClient apiClient;
    private LoggedInUser currentUser;
    private String jwtToken;

    public AppContext(Terminal terminal, ApiClient apiClient) {
        this.terminal = terminal;
        this.apiClient = apiClient;
    }

    public Terminal getTerminal() {
        return terminal;
    }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public LoggedInUser getCurrentUser() {
        return currentUser;
    }

    public void setCurrentUser(LoggedInUser currentUser) {
        this.currentUser = currentUser;
    }

    public String getJwtToken() {
        return jwtToken;
    }

    public void setJwtToken(String jwtToken) {
        this.jwtToken = jwtToken;
    }
}
