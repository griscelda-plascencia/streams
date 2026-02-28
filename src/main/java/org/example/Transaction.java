package org.example;

public class Transaction {
    //amount(double), currency(String), and status(String)
    double amount;
    String currency;
    String status;

    public Transaction(double amount, String currency, String status) {
        this.amount = amount;
        this.currency = currency;
        this.status = status;
    }
}
