import java.util.*;

class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return id + " - " + name + " - " + salary;
    }
}

public class PartA {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
            new Employee(1, "Payal", 55000),
            new Employee(2, "Amit", 40000),
            new Employee(3, "Riya", 60000),
            new Employee(4, "Vikram", 50000)
        );

        System.out.println("Original List:");
        employees.forEach(System.out::println);

        // Sort by salary (ascending)
        employees.sort((e1, e2) -> Double.compare(e1.salary, e2.salary));
        System.out.println("\nSorted by Salary:");
        employees.forEach(System.out::println);

        // Sort by name (alphabetically)
        employees.sort((e1, e2) -> e1.name.compareTo(e2.name));
        System.out.println("\nSorted by Name:");
        employees.forEach(System.out::println);
    }
}
import java.util.*;
import java.util.stream.*;

class Student {
    int id;
    String name;
    double marks;

    Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return id + " - " + name + " - " + marks;
    }
}

public class PartB {
    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
            new Student(1, "Payal", 82.5),
            new Student(2, "Rohit", 55.0),
            new Student(3, "Asha", 72.0),
            new Student(4, "Nikhil", 64.5)
        );

        System.out.println("Students with marks > 60 sorted by name:");
        students.stream()
                .filter(s -> s.marks > 60)
                .sorted(Comparator.comparing(s -> s.name))
                .forEach(System.out::println);
    }
}
import java.util.*;
import java.util.stream.*;

class Product {
    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    @Override
    public String toString() {
        return id + " - " + name + " - " + price;
    }
}

public class PartC {
    public static void main(String[] args) {
        List<Product> products = Arrays.asList(
            new Product(1, "Laptop", 75000),
            new Product(2, "Mouse", 800),
            new Product(3, "Keyboard", 1200),
            new Product(4, "Monitor", 15000),
            new Product(5, "Phone", 30000)
        );

        // 1️⃣ Filter products with price > 1000
        System.out.println("Products with price > 1000:");
        products.stream()
                .filter(p -> p.price > 1000)
                .forEach(System.out::println);

        // 2️⃣ Sort products by price
        System.out.println("\nProducts sorted by price:");
        products.stream()
                .sorted(Comparator.comparingDouble(p -> p.price))
                .forEach(System.out::println);

        // 3️⃣ Map to names and collect into a list
        List<String> productNames = products.stream()
                                            .map(p -> p.name)
                                            .collect(Collectors.toList());
        System.out.println("\nList of Product Names: " + productNames);

        // 4️⃣ Find average price
        double avgPrice = products.stream()
                                  .mapToDouble(p -> p.price)
                                  .average()
                                  .orElse(0.0);
        System.out.println("\nAverage Price: " + avgPrice);
    }
}
