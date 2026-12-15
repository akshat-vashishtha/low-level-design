package org.learning.designpatterns.behavioral;

import java.util.List;

public class ChainOfResponsibilityDemo {

    public static void main(String[] args) {
        Handler authentication = new AuthenticationHandler();
        Handler authorization = new AuthorizationHandler();
        Handler dispatcher = new DispatcherHandler();
        Handler controller = new ControllerHandler();

        authentication.setNext(authorization);
        authorization.setNext(dispatcher);
        dispatcher.setNext(controller);
        Request request = new Request("john", "ADMIN");

        authentication.handle(request);
    }

}

class Request {
    private String username;
    private String role;

    public Request(String username, String role) {
        this.username = username;
        this.role = role;
    }

    public String getRole() {
        return role;
    }

    public String getUsername() {
        return username;
    }
}

abstract class Handler {
    protected Handler next;

    public void setNext(Handler next) {
        this.next = next;
    }

    public abstract void handle(Request request);

    protected void forward(Request request) {
        if (next!=null) {
            next.handle(request);
        }
    }
}

class AuthenticationHandler extends Handler {

    @Override
    public void handle(Request request) {
        if (request.getUsername()==null) {
            System.out.println("401 Unauthorized");
            return;
        }
        System.out.println("Authentication successful");
        forward(request);
    }
}

class AuthorizationHandler extends Handler {

    @Override
    public void handle(Request request) {
        if (!request.getRole().equals("ADMIN")) {
            System.out.println("403 Forbidden");
            return;
        }
        System.out.println("Authorization successful");
        forward(request);
    }
}

class DispatcherHandler extends Handler {

    @Override
    public void handle(Request request) {
        System.out.println("Logging request: " + request);
        forward(request);
    }

}

class ControllerHandler extends Handler {

    @Override
    public void handle(Request request) {
        System.out.println("Controller executing...");
    }

}