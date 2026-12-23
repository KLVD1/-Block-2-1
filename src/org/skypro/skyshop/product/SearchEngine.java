package org.skypro.skyshop.product;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;


public class SearchEngine {
    private final Set<Searchable> items = new HashSet<>();

    public void add(Searchable item) {
        items.add(item);
    }

    public Set<Searchable> search(String query) {
        Set<Searchable> results = new TreeSet<>(new SearchableComparator());
        for (Searchable item : items) {
            if (item.getSearchTerm().toLowerCase().contains(query.toLowerCase())) {
                results.add(item);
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