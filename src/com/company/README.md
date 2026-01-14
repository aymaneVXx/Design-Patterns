## Exercise CoR + Observer 

## Chain of Responsibility
The web server processes requests using a chain of handlers:
- ExistingContentCheckRequestHandler (404)
- PolicyCheckRequestHandler (403)
- RenderContentHandler (200)
Each handler either processes the request or passes it to the next handler.

## Observer Pattern
The WebServer implements WebRequestObservable.
A FileLogger observes the server and logs every incoming request into a file (logs.txt).

## Proxy Pattern 
A WebServerProxy implements the same interface as WebServer.
It logs requests to a file before delegating the call to the real WebServer.
This solution replaces the Observer pattern for logging.

Execution:
- Main.java → Chain of Responsibility + Observer
- MainProxy.java → Chain of Responsibility + Proxy