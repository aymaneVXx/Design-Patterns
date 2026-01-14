package com.company;

public class MainProxy {

    public static void main(String[] args) {

        // Chain of Responsibility
        RequestHandler existing = new ExistingContentCheckRequestHandler();
        RequestHandler policy = new PolicyCheckRequestHandler();
        RequestHandler render = new RenderContentHandler();
        existing.setSuccessor(policy).setSuccessor(render);

        WebServer realServer = new WebServer(existing);

        // Proxy logging 
        FileLogger fileLogger = new FileLogger("logs.txt");
        IWebServer server = new WebServerProxy(realServer, fileLogger);

        User regularUser = new User(false);
        User adminUser = new User(true);

        server.getRequest(new WebRequest("/dashboard", regularUser));
        server.getRequest(new WebRequest("/dashboard/nonExistingPage", adminUser));
        server.getRequest(new WebRequest("/dashboard", adminUser));
        server.getRequest(new WebRequest("/home", regularUser));
    }
}
