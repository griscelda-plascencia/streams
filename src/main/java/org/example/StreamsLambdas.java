package org.example;

import java.util.ArrayList;
import java.util.List;

public class StreamsLambdas {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("Alice", 30, "HR", 50000.0));
        employees.add(new Employee("Daniel", 25, "IT", 80000.0));
        employees.add(new Employee("Pedro", 28, "IT", 95000.0));
        employees.add(new Employee("Erika", 25, "Finances", 40000.0));

        List<String> employeesName = employees.stream()
                .filter( e -> e.department.equals("IT"))
                .sorted((e1, e2) -> Double.compare(e2.salary, e1.salary))
                .map(e -> e.name)
                .toList();

        employeesName.forEach(System.out::println);

    }
}