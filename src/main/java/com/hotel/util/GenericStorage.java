package com.hotel.util;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * Generic storage class demonstrating Week 7 concepts:
 * - Generic classes with two type parameters
 * - Bounded types
 * - Generic methods
 */
public class GenericStorage<K, V extends Identifiable> {
    private final List<GenericItem<K, V>> items;
    
    // Constructor
    public GenericStorage() {
        this.items = new ArrayList<>();
    }
    
    // Generic method with bounded type parameter
    public <T extends V> boolean add(T item) {
        if (item != null && item.getId() != null) {
            GenericItem<K, V> genericItem = new GenericItem<>(generateKey(item), item);
            return items.add(genericItem);
        }
        return false;
    }
    
    // Generic method demonstrating wildcard usage
    public List<? extends V> findAll() {
        return items.stream()
                .map(GenericItem::getValue)
                .collect(Collectors.toList());
    }
    
    // Generic method with predicate parameter
    public List<V> findWhere(Predicate<? super V> condition) {
        return items.stream()
                .map(GenericItem::getValue)
                .filter(condition)
                .collect(Collectors.toList());
    }
    
    // Generic method for finding by ID
    public V findById(K key) {
        return items.stream()
                .filter(item -> item.getKey().equals(key))
                .map(GenericItem::getValue)
                .findFirst()
                .orElse(null);
    }
    
    // Generic method for removing by ID
    public boolean remove(K key) {
        return items.removeIf(item -> item.getKey().equals(key));
    }
    
    // Generic method for updating
    public <T extends V> boolean update(K key, T newItem) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getKey().equals(key)) {
                items.set(i, new GenericItem<>(key, newItem));
                return true;
            }
        }
        return false;
    }
    
    // Generic method for counting
    public <T extends V> long count(Class<T> type) {
        return items.stream()
                .map(GenericItem::getValue)
                .filter(type::isInstance)
                .count();
    }
    
    // Generic method demonstrating bounded wildcard
    public void processAll(Processor<? super V> processor) {
        items.stream()
                .map(GenericItem::getValue)
                .forEach(processor::process);
    }
    
    // Private helper method
    private K generateKey(V item) {
        // This is a simplified key generation
        // In a real application, you might use UUID or other strategies
        return (K) item.getId();
    }
    
    // Inner generic class
    private static class GenericItem<K, V> {
        private final K key;
        private final V value;
        
        public GenericItem(K key, V value) {
            this.key = key;
            this.value = value;
        }
        
        public K getKey() {
            return key;
        }
        
        public V getValue() {
            return value;
        }
    }
    
    // Functional interface for processing
    @FunctionalInterface
    public interface Processor<T> {
        void process(T item);
    }
}
