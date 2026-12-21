package org.skypro.skyshop;

import org.skypro.skyshop.article.Article;
import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.BestResultNotFound;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;
import org.skypro.skyshop.product.Searchable;
import org.skypro.skyshop.product.SimpleProduct;
import org.skypro.skyshop.product.SearchEngine;
import org.skypro.skyshop.product.Product;

import java.util.List;
import java.util.Map;

public class App {
    public static void main(String[] args) {
        ProductBasket basket = new ProductBasket();

        basket.addProduct(new SimpleProduct("Хлеб", 50));
        basket.addProduct(new DiscountedProduct("Ноутбук", 100_000, 15));
        basket.addProduct(new FixPriceProduct("Скрепка"));
        basket.addProduct(new SimpleProduct("Молоко", 80));
        basket.addProduct(new SimpleProduct("Молоко", 80));
        basket.addProduct(new DiscountedProduct("Наушники", 5_000, 50));

        System.out.println("=== Корзина до удаления ===");
        basket.print();

        System.out.println("=== Удаление существующего продукта ===");
        List<org.skypro.skyshop.product.Product> removed = basket.removeProductsByName("Молоко");
        if (removed.isEmpty()) {
            System.out.println("Список пуст");
        } else {
            System.out.println("Удалённые продукты:");
            for (org.skypro.skyshop.product.Product product : removed) {
                System.out.println(product);
            }
        }
        basket.print();

        System.out.println("=== Удаление несуществующего продукта ===");
        List<org.skypro.skyshop.product.Product> notRemoved = basket.removeProductsByName("Кофемашина");
        if (notRemoved.isEmpty()) {
            System.out.println("Список пуст");
        } else {
            System.out.println("Удалённые продукты:");
            for (org.skypro.skyshop.product.Product product : notRemoved) {
                System.out.println(product);
            }
        }
        basket.print();

        SearchEngine engine = new SearchEngine();
        engine.add(new SimpleProduct("Хлеб", 50));
        engine.add(new DiscountedProduct("Ноутбук", 100_000, 15));
        engine.add(new FixPriceProduct("Скрепка"));
        engine.add(new SimpleProduct("Молоко", 80));
        engine.add(new DiscountedProduct("Наушники", 5_000, 50));
        engine.add(new Article("Как выбрать хлеб", "Свежий хлеб имеет хрустящую корочку. Хлеб — основа рациона."));
        engine.add(new Article("Ноутбук для учёбы", "Для учёбы достаточно 16 ГБ оперативной памяти."));
        engine.add(new Article("Польза молока", "Молоко богато кальцием и белком."));

        printSearch(engine.search("хлеб"));
        printSearch(engine.search("молок"));
        printSearch(engine.search("ноутбук"));
        printSearch(engine.search("кофемашина"));

        System.out.println("=== Проверка валидации ===");
        trySimple("", 50);
        trySimple("   ", 50);
        trySimple("Товар без цены", 0);
        trySimple("Товар с минусом", -10);
        tryDiscounted("Товар без базовой цены", 0, 10);
        tryDiscounted("Товар со скидкой 101", 1000, 101);
        tryDiscounted("Товар со скидкой -5", 1000, -5);

        System.out.println("=== Поиск лучшего результата ===");
        try {
            Searchable best = engine.searchBestResult("хлеб");
            System.out.println("Лучший результат: " + best.getStringRepresentation());
        } catch (BestResultNotFound e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        try {
            Searchable best = engine.searchBestResult("кофемашина");
            System.out.println("Лучший результат: " + best.getStringRepresentation());
        } catch (BestResultNotFound e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static void printSearch(Map<String, Searchable> results) {
        System.out.println("=== Результаты поиска ===");
        for (Map.Entry<String, Searchable> entry : results.entrySet()) {
            System.out.println(entry.getValue().getStringRepresentation());
        }
    }

    private static void trySimple(String name, int price) {
        try {
            SimpleProduct product = new SimpleProduct(name, price);
            System.out.println("Создан товар: " + product);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка создания товара: " + e.getMessage());
        }
    }

    private static void tryDiscounted(String name, int basePrice, int discount) {
        try {
            DiscountedProduct product = new DiscountedProduct(name, basePrice, discount);
            System.out.println("Создан товар: " + product);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка создания товара: " + e.getMessage());
        }
    }
}