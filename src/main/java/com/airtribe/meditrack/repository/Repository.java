package main.java.com.airtribe.meditrack.repository;

import java.util.Collection;

public interface Repository<T> {

    void save(String id, T entity);

    T findById(String id);

    Collection<T> findAll();

    void delete(String id);

    boolean exists(String id);
}