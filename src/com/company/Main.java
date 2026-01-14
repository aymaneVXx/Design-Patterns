package com.company;

public class Main {

    public static void main(String[] args) {

        // Chain of Responsibility
        RequestHandler existing = new ExistingContentCheckRequestHandler();
        RequestHandler policy = new PolicyCheckRequestHandler();
        RequestHandler render = new RenderContentHandler();
        existing.setSuccessor(policy).setSuccessor(render);

        WebServer webServer = new WebServer(existing);

        // Observer
        FileLogger fileLogger = new FileLogger("logs.txt");
        webServer.attach(fileLogger);

        User regularUser = new User(false);
        User adminUser = new User(true);

        webServer.getRequest(new WebRequest("/dashboard", regularUser));
        webServer.getRequest(new WebRequest("/dashboard/nonExistingPage", adminUser));
        webServer.getRequest(new WebRequest("/dashboard", adminUser));
        webServer.getRequest(new WebRequest("/home", regularUser));
    }
}
