package org.skypro.skyshop.product;

public class BestResultNotFound extends Exception {

    public BestResultNotFound(String search) {
        super("Для запроса «" + search + "» не нашлось подходящей статьи");
    }
}