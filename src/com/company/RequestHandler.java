package com.company;

public abstract class RequestHandler {
    protected RequestHandler successor;

    public RequestHandler setSuccessor(RequestHandler successor) {
        this.successor = successor;
        return successor;
    }

    public abstract void handleRequest(WebRequest request, WebServer server);

    protected void passToNext(WebRequest request, WebServer server) {
        if (successor != null) successor.handleRequest(request, server);
    }
}
