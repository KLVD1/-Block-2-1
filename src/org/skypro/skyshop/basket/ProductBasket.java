package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ProductBasket {
    private final Map<String, List<Product>> products = new LinkedHashMap<>();

    public void addProduct(Product product) {
        List<Product> productList = products.get(product.getName());
        if (productList == null) {
            productList = new ArrayList<>();
            products.put(product.getName(), productList);
        }
        productList.add(product);
    }

    public List<Product> removeProductsByName(String name) {
        List<Product> removed = products.remove(name);
        if (removed == null) {
            return new ArrayList<>();
        }
        return removed;
    }

    public void print() {
        if (products.isEmpty()) {
            System.out.println("В корзине пусто");
            return;
        }
        int total = 0;
        int specialCount = 0;
        for (List<Product> productList : products.values()) {
            for (Product product : productList) {
                System.out.println(product);
                total += product.getPrice();
                if (product.isSpecial()) {
                    specialCount++;
                }
            }
        }
        System.out.println("Итого: " + total);
        System.out.println("Специальных товаров: " + specialCount);
    }
}