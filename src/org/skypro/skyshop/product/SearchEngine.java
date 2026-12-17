package org.skypro.skyshop.product;

public class SearchEngine {

    private final Searchable[] items;
    private int count = 0;

    public SearchEngine(int capacity) {
        this.items = new Searchable[capacity];
    }

    public void add(Searchable item) {
        if (count < items.length) {
            items[count] = item;
            count++;
        } else {
            System.out.println("Поисковый движок заполнен, объект не добавлен: "
                    + item.getStringRepresentation());
        }
    }

    public Searchable[] search(String query) {
        Searchable[] results = new Searchable[5];
        int found = 0;

        for (Searchable item : items) {
            if (item == null) {
                continue;
            }
            if (item.getSearchTerm().contains(query)) {
                results[found] = item;
                found++;
                if (found == 5) {
                    break;
                }
            }
        }
        return results;
    }
}