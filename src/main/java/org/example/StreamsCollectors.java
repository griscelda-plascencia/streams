package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamsCollectors {
    public static void main(String[] args) {
        List<Transaction> transactions = new ArrayList<>();
        transactions.add(new Transaction(150.75, "USD", "Completed"));
        transactions.add(new Transaction(18000.15, "MXN", "Pending"));
        transactions.add(new Transaction(150.75, "USD", "Pending"));
        transactions.add(new Transaction(10000.05, "MXN", "Completed"));
        transactions.add(new Transaction(20000.88, "MXN", "Completed"));

        Map<String, Double> result = transactions.stream()
                .filter(t -> t.status.equals("Completed"))
                .collect(Collectors.groupingBy(t -> t.currency, Collectors.summingDouble(t -> t.amount)));

        result.forEach((key,value) -> System.out.println(key + " : " + value));

    }
}