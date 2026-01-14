package com.company;

public class PolicyCheckRequestHandler extends RequestHandler {

    @Override
    public void handleRequest(WebRequest request, WebServer server) {
        String path = request.getPath();
        User user = request.getLoggedUser();

        if ("/dashboard".equals(path) && !user.isAdmin()) {
            server.respond("Status 403 : user is not authorized to access this content");
            return;
        }
        passToNext(request, server);
    }
}
