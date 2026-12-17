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
    public Searchable searchBestResult(String search) throws BestResultNotFound {
        Searchable best = null;
        int bestScore = 0;

        for (Searchable item : items) {
            if (item == null) {
                continue;
            }
            int score = countOccurrences(item.getSearchTerm(), search);
            if (score > bestScore) {
                bestScore = score;
                best = item;
            }
        }

        if (best == null) {
            throw new BestResultNotFound(search);
        }
        return best;
    }

    private int countOccurrences(String term, String search) {
        if (term == null || search == null || search.isEmpty()) {
            return 0;
        }
        int count = 0;
        int index = term.indexOf(search);
        while (index != -1) {
            count++;
            index = term.indexOf(search, index + search.length());
        }
        return count;
    }
}