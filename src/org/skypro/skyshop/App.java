package org.skypro.skyshop;

import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;
import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.product.SimpleProduct;
import org.skypro.skyshop.article.Article;
import org.skypro.skyshop.product.SearchEngine;
import org.skypro.skyshop.product.Searchable;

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

        engine.add(new Article("Как выбрать хлеб", "Свежий хлеб имеет хрустящую корочку."));
        engine.add(new Article("Ноутбук для учёбы", "Для учёбы достаточно 16 ГБ оперативной памяти."));
        engine.add(new Article("Польза молока", "Молоко богато кальцием и белком."));

    printSearch(engine.search("Хлеб"));
    printSearch(engine.search("Молок"));
    printSearch(engine.search("Ноутбук"));
    printSearch(engine.search("Кофемашина"));
}

private static void printSearch(Searchable[] results) {
    System.out.println("=== Результаты поиска ===");
    for (Searchable result : results) {
        if (result != null) {
            System.out.println(result.getStringRepresentation());
        }
    }
    System.out.println();
}
}