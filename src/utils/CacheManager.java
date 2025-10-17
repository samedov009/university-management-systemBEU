package utils;

import java.util.WeakHashMap;

/**
 * Singleton CacheManager
 * WeakHashMap ilə cache idarəsi
 */
public class CacheManager<K, V> {

    private static CacheManager<?, ?> instance;
    private final WeakHashMap<K, V> cache;

    private CacheManager() {
        cache = new WeakHashMap<>();
    }

    @SuppressWarnings("unchecked")
    public static <K, V> CacheManager<K, V> getInstance() {
        if (instance == null) {
            instance = new CacheManager<>();
        }
        return (CacheManager<K, V>) instance;
    }

    public void put(K key, V value) {
        cache.put(key, value);
    }

    public V get(K key) {
        return cache.get(key);
    }

    public void remove(K key) {
        cache.remove(key);
    }
}

