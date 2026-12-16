package org.learning.designpatterns.behavioral;

import java.util.List;

public class CommandDemo {

    public static void main(String[] args) {
        PaymentService paymentService = new PaymentService();
        InventoryService inventoryService = new InventoryService();
        NotificationService notificationService = new NotificationService();

        Command paymentCommand = new ProcessPaymentCommand(paymentService);
        Command inventoryCommand = new UpdateInventoryCommand(inventoryService);
        Command notificationCommand = new SendConfirmationCommand(notificationService);
        List<Command> commandList = List.of(paymentCommand, inventoryCommand, notificationCommand);

        OrderProcessor processor = new OrderProcessor();
        for (Command command : commandList) {
            processor.process(command);
        }
    }

}


class PaymentService {

    public void processPayment() {
        System.out.println("Payment processed successfully");
    }
}

class InventoryService {

    public void updateInventory() {
        System.out.println("Inventory updated successfully");
    }
}

class NotificationService {

    public void sendConfirmation() {
        System.out.println("Order confirmation sent");
    }
}

interface Command {
    void execute();
}

class ProcessPaymentCommand implements Command {

    private final PaymentService paymentService;

    public ProcessPaymentCommand(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @Override
    public void execute() {
        paymentService.processPayment();
    }

}

class UpdateInventoryCommand implements Command {

    private final InventoryService inventoryService;

    public UpdateInventoryCommand(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @Override
    public void execute() {
        inventoryService.updateInventory();
    }

}

class SendConfirmationCommand implements Command {

    private final NotificationService notificationService;

    public SendConfirmationCommand(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @Override
    public void execute() {
        notificationService.sendConfirmation();
    }

}

class OrderProcessor {
    void process(Command command) {
        command.execute();
    }
}


