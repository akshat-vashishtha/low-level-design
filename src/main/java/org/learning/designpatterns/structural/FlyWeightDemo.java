package org.learning.designpatterns.structural;

import java.util.HashMap;
import java.util.Map;

public class FlyWeightDemo {

    public static void main(String[] args) {
        TransactionType neft = TransactionFactory.getTransactionType("NEFT");
        TransactionType imps = TransactionFactory.getTransactionType("IMPS");
        BankTransaction txn1 = new BankTransaction("TXN101", 5000, neft);
        BankTransaction txn2 = new BankTransaction("TXN102", 10000, neft);
        BankTransaction txn3 = new BankTransaction("TXN103", 2000, imps);

        txn1.execute();
        txn2.execute();
        txn3.execute();

        System.out.println(txn1.getTransactionType() == txn2.getTransactionType());
    }

}

class TransactionType {
    private final String type;
    private final double charge;

    public TransactionType(String type, double charge) {
        this.type = type;
        this.charge = charge;
    }

    public void process(String transactionId, double amount) {
        System.out.println("Transaction Id :: " + transactionId + " Amount :: " + amount + " Charge :: " + charge);
    }

}

class TransactionFactory {
    private static Map<String, TransactionType> transactionTypeMap = new HashMap<>();

    public static TransactionType getTransactionType(String type) {
        return transactionTypeMap.computeIfAbsent(type, key -> {
            switch (key) {
                case "NEFT": return new TransactionType("NEFT", 2.0);
                case "RTGS": return new TransactionType("RTGS", 25.0);
                case "IMPS": return new TransactionType("IMPS", 5.0);
                default: throw new IllegalArgumentException("Invalid type");
            }
        });
    }

}

class BankTransaction {

    private final String transactionId;
    private final double amount;
    private final TransactionType transactionType;

    public BankTransaction(String transactionId, double amount, TransactionType transactionType) {
        this.transactionId = transactionId;
        this.amount = amount;
        this.transactionType = transactionType;
    }

    public void execute() {
        transactionType.process(transactionId, amount);
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }
}