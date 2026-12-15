package org.learning.designpatterns.behavioral;

public class TemplateDemo {

    public static void main(String[] args) {
        String request = "{id:123}";
        String event = "{name: Akshat Vashishtha}";

        Pipeline apiPipeline = new OrderApiPipeline();
        Pipeline eventPipeline = new OrderEventPipeline();

        apiPipeline.process(request);
        eventPipeline.process(event);
    }

}


interface Pipeline {
    void process(String input);
}

abstract class ApiPipeline implements Pipeline {

    @Override
    public final void process(String request) {
        authenticate(request);
        validate(request);
        executeBusinessLogic(request);
        generateResponse(request);
    }

    protected abstract void authenticate(String request);
    protected abstract void validate(String request);
    protected abstract void executeBusinessLogic(String request);
    protected abstract void generateResponse(String request);
}

abstract class EventPipeline implements Pipeline {

    @Override
    public final void process(String event) {
        deserialize(event);
        validate(event);
        executeBusinessLogic(event);
        acknowledge(event);
    }

    protected abstract void deserialize(String event);
    protected abstract void validate(String event);
    protected abstract void executeBusinessLogic(String event);
    protected abstract void acknowledge(String event);
}


class OrderApiPipeline extends ApiPipeline {

    @Override
    protected void authenticate(String request) {
        System.out.println("Authenticating API request");
    }

    @Override
    protected void validate(String request) {
        System.out.println("Validating payment request");
    }

    @Override
    protected void executeBusinessLogic(String request) {
        System.out.println("Processing Order");
    }

    @Override
    protected void generateResponse(String request) {
        System.out.println("Generating HTTP response");
    }
}

class OrderEventPipeline extends EventPipeline {

    @Override
    protected void deserialize(String event) {
        System.out.println("Deserializing order event");
    }

    @Override
    protected void validate(String event) {
        System.out.println("Validating order event");
    }

    @Override
    protected void executeBusinessLogic(String event) {
        System.out.println("Updating order status");
    }

    @Override
    protected void acknowledge(String event) {
        System.out.println("Acknowledging event");
    }
}

