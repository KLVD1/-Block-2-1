package org.skypro.skyshop;

import org.skypro.skyshop.article.Article;
import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.BestResultNotFound;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;
import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.product.SearchEngine;
import org.skypro.skyshop.product.Searchable;
import org.skypro.skyshop.product.SimpleProduct;

public class App {
    public static void main(String[] args) {
        ProductBasket basket = new ProductBasket();

        basket.addProduct(new SimpleProduct("Хлеб", 50));
        basket.addProduct(new DiscountedProduct("Ноутбук", 100_000, 15));
        basket.addProduct(new FixPriceProduct("Скрепка"));
        basket.addProduct(new SimpleProduct("Молоко", 80));
        basket.addProduct(new DiscountedProduct("Наушники", 5_000, 50));

        basket.print();

        SearchEngine engine = new SearchEngine(10);
        engine.add(new SimpleProduct("Хлеб", 50));
        engine.add(new DiscountedProduct("Ноутбук", 100_000, 15));
        engine.add(new FixPriceProduct("Скрепка"));
        engine.add(new SimpleProduct("Молоко", 80));
        engine.add(new DiscountedProduct("Наушники", 5_000, 50));
        engine.add(new Article("Как выбрать хлеб", "Свежий хлеб имеет хрустящую корочку. Хлеб — основа рациона."));
        engine.add(new Article("Ноутбук для учёбы", "Для учёбы достаточно 16 ГБ оперативной памяти."));
        engine.add(new Article("Польза молока", "Молоко богато кальцием и белком."));

        printSearch(engine.search("Хлеб"));
        printSearch(engine.search("Молок"));
        printSearch(engine.search("Ноутбук"));
        printSearch(engine.search("Кофемашина"));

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

    private static void printSearch(Searchable[] results) {
        System.out.println("=== Результаты поиска ===");
        for (Searchable result : results) {
            if (result != null) {
                System.out.println(result.getStringRepresentation());
            }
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