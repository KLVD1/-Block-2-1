package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Collection;

public class ProductBasket {
    private final Map<String, List<Product>> products = new HashMap<>();

    public void addProduct(Product product) {
        products.computeIfAbsent(product.getName(), k -> new ArrayList<>()).add(product);
    }

    public int getTotalCost() {
        return products.values().stream()
                .flatMap(Collection::stream)
                .mapToInt(Product::getPrice)
                .sum();
    }

    private long getSpecialCount() {
        return products.values().stream()
                .flatMap(Collection::stream)
                .filter(Product::isSpecial)
                .count();
    }

    public void print() {
        if (products.isEmpty()) {
            System.out.println("Список пуст");
            return;
        }

        long specialCount = getSpecialCount();

        products.values().stream()
                .flatMap(Collection::stream)
                .forEach(System.out::println);

        System.out.println("Итого: " + getTotalCost());
        System.out.println("Специальных товаров: " + specialCount);
    }

    public List<Product> removeProductsByName(String name) {
        List<Product> removed = new ArrayList<>();
        products.values().forEach(list -> {
            list.removeIf(product -> {
                if (product.getName().equals(name)) {
                    removed.add(product);
                    return true;
                }
                return false;
            });
        });
        products.entrySet().removeIf(entry -> entry.getValue().isEmpty());
        return removed;
    }

    public long countTotalProducts() {
        return products.values().stream()
                .flatMap(Collection::stream)
                .count();
    }
}