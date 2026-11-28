package app;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Product> products = Arrays.asList(
                new Product("Laptop", "Electronics", 1200.0),
                new Product("Coffee Maker", "Appliances", 80.0),
                new Product("Headphones", "Electronics", 150.0),
                new Product("Blender", "Appliances", 50.0),
                new Product("Desk Lamp", "Home", 45.0)
        );

        Map<String, Double> averagePriceByCategory = products.stream()
                .collect(Collectors.groupingBy(
                        Product::getCategory,
                        Collectors.averagingDouble(Product::getPrice)
                ));

        System.out.println("Средние цены по категориям: " + averagePriceByCategory);

        var highestAvgCategory = averagePriceByCategory.entrySet()
                .stream()
                .max(Map.Entry.comparingByValue());
        highestAvgCategory.ifPresentOrElse(
                entry -> System.out.printf("Категория с самой высокой средней ценой: %s (%.2f)%n",
                        entry.getKey(), entry.getValue()),
                () -> System.out.println("Список продуктов пуст.")
        );
    }
}