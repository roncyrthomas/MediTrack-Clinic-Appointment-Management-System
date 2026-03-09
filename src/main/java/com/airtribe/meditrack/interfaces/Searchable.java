package main.java.com.airtribe.meditrack.interfaces;

import java.util.List;

public interface Searchable<T> {

    T searchById(String id);

    List<T> searchByName(String name);
    default Boolean isEmpty(List<T> results) {
        return results == null || results.isEmpty();
    }

}