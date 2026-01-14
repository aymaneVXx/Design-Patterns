package com.company;

public class WebServerProxy implements IWebServer {

    private final WebServer realWebServer;
    private final FileLogger logger;

    public WebServerProxy(WebServer realWebServer, FileLogger logger) {
        this.realWebServer = realWebServer;
        this.logger = logger;
    }

    @Override
    public String getRequest(WebRequest request) {

        // PROXY RESPONSABILITY: logging
        String who = request.getLoggedUser().isAdmin()
                ? "admin user"
                : "non admin user";

        logger.log("Request made to " + request.getPath() + " by " + who);

        // delegate to real server
        return realWebServer.getRequest(request);
    }
}
