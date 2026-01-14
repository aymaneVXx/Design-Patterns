package com.company;

public class ExistingContentCheckRequestHandler extends RequestHandler {

    @Override
    public void handleRequest(WebRequest request, WebServer server) {
        String path = request.getPath();

        boolean valid = "/dashboard".equals(path) || "/home".equals(path);

        if (!valid) {
            server.respond("Status 404 : Page missing");
            return;
        }
        passToNext(request, server);
    }
}
