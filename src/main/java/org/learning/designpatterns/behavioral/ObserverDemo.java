package org.learning.designpatterns.behavioral;

import java.util.ArrayList;
import java.util.List;

public class ObserverDemo {

    public static void main(String[] args) {
        Observer webSocketObserver = new WebSocketObserver();
        Observer analyticsObserver = new AnalyticsObserver();

        MessagePublisher messagePublisher = new MessagePublisher();
        messagePublisher.subscribe(webSocketObserver);
        messagePublisher.subscribe(analyticsObserver);

        messagePublisher.notifyObservers("start");
    }

}

interface Observer {
    void change(String status);
}

class WebSocketObserver implements Observer {
    @Override
    public void change(String status) {
        System.out.println("WebSocketObserver detect changes :: " + status);
    }
}

class AnalyticsObserver implements Observer {
    @Override
    public void change(String status) {
        System.out.println("AnalyticsObserver detect changes :: " + status);
    }
}

interface Publisher {
    void subscribe(Observer observer);
    void unSubscribe(Observer observer);
    void notifyObservers(String status);
}

class MessagePublisher implements Publisher {

    private String status;
    private List<Observer> observers;

    public MessagePublisher() {
        observers = new ArrayList<>();
    }

    @Override
    public void subscribe(Observer observer) {
        observers.add(observer);
        System.out.println("New Subscriber Added");
    }

    @Override
    public void unSubscribe(Observer observer) {
        observers.remove(observer);
        System.out.println("Observer unsubscribed");
    }

    @Override
    public void notifyObservers(String status) {
        for (Observer observer: observers) {
                observer.change(status);
        }
    }
}