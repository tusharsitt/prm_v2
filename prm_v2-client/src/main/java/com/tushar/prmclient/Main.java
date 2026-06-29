package com.tushar.prmclient;

import com.tushar.prmclient.api.HttpApiClient;
import com.tushar.prmclient.context.AppContext;
import com.tushar.prmclient.screen.auth.LoginScreen;
import com.tushar.prmclient.terminal.AnsiTerminal;

public class Main {

    public static void main(String[] args) {
        HttpApiClient apiClient = new HttpApiClient();
        AppContext context = new AppContext(new AnsiTerminal(), apiClient);
        apiClient.attachContext(context);

        new LoginScreen().show(context);
    }
}
