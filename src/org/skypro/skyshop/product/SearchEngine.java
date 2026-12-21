package org.skypro.skyshop.product;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class SearchEngine {
    private final List<Searchable> items = new ArrayList<>();

    public void add(Searchable item) {
        items.add(item);
    }

    public Map<String, Searchable> search(String query) {
        Map<String, Searchable> results = new TreeMap<>();
        for (Searchable item : items) {
            if (item.getSearchTerm().toLowerCase().contains(query.toLowerCase())) {
                results.put(item.getSearchTerm(), item);
            }
        }
        return results;
    }

    public Searchable searchBestResult(String search) throws BestResultNotFound {
        Searchable best = null;
        int bestScore = 0;

        for (Searchable item : items) {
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