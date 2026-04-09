package com.hotel.util;

/**
 * Generic Pair class demonstrating Week 7 concepts:
 * - Generic classes with two type parameters
 * - Bounded types
 * - Generic methods
 */
public class GenericPair<K, V> {
    private final K key;
    private final V value;
    
    // Constructor demonstrating generic type parameters
    public GenericPair(K key, V value) {
        this.key = key;
        this.value = value;
    }
    
    // Generic methods
    public K getKey() {
        return key;
    }
    
    public V getValue() {
        return value;
    }
    
    // Generic method with bounded type parameter
    public static <T extends Comparable<T>> GenericPair<T, T> minMax(T[] array) {
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("Array cannot be null or empty");
        }
        
        T min = array[0];
        T max = array[0];
        
        for (T element : array) {
            if (element.compareTo(min) < 0) {
                min = element;
            }
            if (element.compareTo(max) > 0) {
                max = element;
            }
        }
        
        return new GenericPair<>(min, max);
    }
    
    // Generic method demonstrating wildcard usage
    public static <T> void swap(GenericPair<T, T> pair) {
        // This is a demonstration of generic method concept
        // In practice, this would require mutable pair implementation
        System.out.println("Swapping values in pair: " + pair.getKey() + " <-> " + pair.getValue());
    }
    
    // Generic method for type checking
    public static <T> boolean isInstance(Object obj, Class<T> type) {
        return type.isInstance(obj);
    }
    
    @Override
    public String toString() {
        return "Pair{key=" + key + ", value=" + value + "}";
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        GenericPair<?, ?> pair = (GenericPair<?, ?>) obj;
        return (key != null ? key.equals(pair.key) : pair.key == null) &&
               (value != null ? value.equals(pair.value) : pair.value == null);
    }
    
    @Override
    public int hashCode() {
        int result = key != null ? key.hashCode() : 0;
        result = 31 * result + (value != null ? value.hashCode() : 0);
        return result;
    }
}
