package org.learning.designpatterns.behavioral;

import java.util.ArrayList;
import java.util.List;

public class MediatorDemo {

    public static void main(String[] args) {
        MiddlewareMediator mediator = new MiddlewareMediator();

        Component source1 = new SourceSystem(mediator);
        Component source2 = new SourceSystem(mediator);

        Component destination1 = new DestinationSystem(mediator);
        Component destination2 = new DestinationSystem(mediator);

        mediator.addComponent(source1);
        mediator.addComponent(source2);
        mediator.addComponent(destination1);
        mediator.addComponent(destination2);

        source1.send("Hi All");
    }

}

interface Mediator {
    void send(String message, Component sender);
}

// System
interface Component {
    void send(String message);
    void receive(String message);
}

class MiddlewareMediator implements Mediator {

    private List<Component> components;

    public MiddlewareMediator() {
        this.components = new ArrayList<>();
    }

    public void addComponent(Component component) {
        components.add(component);
    }

    @Override
    public void send(String message, Component sender) {
        for (Component component : components) {
            if (component != sender) {
                component.receive(message);
            }
        }
    }

}

class SourceSystem implements Component {

    private Mediator mediator;

    public SourceSystem(Mediator mediator) {
        this.mediator = mediator;
    }

    @Override
    public void send(String message) {
        mediator.send(message, this);
    }

    @Override
    public void receive(String message) {
        System.out.println("Source received: " + message);
    }

}

class DestinationSystem implements Component {

    private Mediator mediator;

    public DestinationSystem(Mediator mediator) {
        this.mediator = mediator;
    }

    @Override
    public void send(String message) {
        mediator.send(message, this);
    }

    @Override
    public void receive(String message) {
        System.out.println("Destination received: " + message);
    }
}
