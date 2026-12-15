package org.learning.designpatterns.structural;

public class DecoratorDemo {

    public static void main(String[] args) {
        EventProcessor processor = new DefaultEventProcessor();
        processor = new ValidationDecorator(processor);
        processor = new LoggingDecorator(processor);
        processor = new MetricsDecorator(processor);

        processor.process("6E123");
    }

}

interface EventProcessor {
    void process(String event);
}

class DefaultEventProcessor implements EventProcessor {

    @Override
    public void process(String event) {
        System.out.println("Default Handling and Business Logic");
    }

}

class EventDecorator implements EventProcessor {

    protected final EventProcessor eventProcessor;

    public EventDecorator(EventProcessor eventProcessor) {
        this.eventProcessor = eventProcessor;
    }

    @Override
    public void process(String event) {
        eventProcessor.process(event);
    }
}

class ValidationDecorator extends EventDecorator {

    public ValidationDecorator(EventProcessor eventProcessor) {
        super(eventProcessor);
    }

    @Override
    public void process(String event) {
        if (event == null) {
            throw new IllegalArgumentException("Invalid event");
        }
        System.out.println("Event validated");
        eventProcessor.process(event);
    }

}

class LoggingDecorator extends EventDecorator {

    public LoggingDecorator(EventProcessor processor) {
        super(processor);
    }

    @Override
    public void process(String event) {
        System.out.println("Log Info :: Received flight event: " + event);
        eventProcessor.process(event);
    }
}

class MetricsDecorator extends EventDecorator {

    public MetricsDecorator(EventProcessor processor) {
        super(processor);
    }

    @Override
    public void process(String event) {
        long startTime = System.currentTimeMillis();
        long executionTime = System.currentTimeMillis() - startTime;
        System.out.println("Processing time: " + executionTime + " ms");
        eventProcessor.process(event);
    }
}