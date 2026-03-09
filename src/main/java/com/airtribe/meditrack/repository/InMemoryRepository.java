package main.java.com.airtribe.meditrack.repository;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class InMemoryRepository<T> implements Repository<T> {

    protected Map<String, T> store;

    public InMemoryRepository() {
        this.store = new HashMap<>();
    }

    @Override
    public void save(String id, T entity) {
        store.put(id, entity);
    }

    @Override
    public T findById(String id) {
        return store.get(id);
    }

    @Override
    public Collection<T> findAll() {
        return store.values();
    }

    @Override
    public void delete(String id) {
        store.remove(id);
    }

    @Override
    public boolean exists(String id) {
        return store.containsKey(id);
    }
}