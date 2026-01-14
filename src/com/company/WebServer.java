package com.company;

import java.util.ArrayList;
import java.util.List;

public class WebServer implements IWebServer, WebRequestObservable {

    private final List<WebRequestObserver> observers = new ArrayList<>();
    private final RequestHandler firstHandler;

    public WebServer(RequestHandler firstHandler) {
        this.firstHandler = firstHandler;
    }

    public String getRequest(WebRequest request) {
        // Observer : notification for each request
        notifyObservers(request);

        // Chain of Responsibility : the chain produces the answer
        firstHandler.handleRequest(request, this);

        return "";
    }

    // Called by the handlers to write the response
    public void respond(String msg) {
        System.out.println(msg);
    }

    @Override
    public void attach(WebRequestObserver observer) {
        observers.add(observer);
    }

    @Override
    public void detach(WebRequestObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(WebRequest webRequest) {
        for (WebRequestObserver o : observers) {
            o.update(webRequest);
        }
    }
}

