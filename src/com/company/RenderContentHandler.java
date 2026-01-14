package com.company;

public class RenderContentHandler extends RequestHandler {

    @Override
    public void handleRequest(WebRequest request, WebServer server) {
        String path = request.getPath();

        if ("/dashboard".equals(path)) {
            server.respond("Status 200 : Dashboard content here");
            return;
        }
        if ("/home".equals(path)) {
            server.respond("Status 200 : Home content here");
            return;
        }

        server.respond("Status 404 : Page missing");
    }
}
