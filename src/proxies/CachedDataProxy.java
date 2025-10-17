package proxies;

import java.util.HashMap;
import java.util.Map;

/**
 * CachedDataProxy
 * Məqsəd: Məlumatları cache-ləyərək performansı artırmaq
 * Real sistemdə database və ya fayl əməliyyatları yerinə keçə bilər
 */
public class CachedDataProxy<K, V> {

    private final Map<K, V> cache = new HashMap<>();
    private final DataProvider<K, V> dataProvider;

    /**
     * DataProvider interface ilə əsl data mənbəyi təyin olunur
     */
    public interface DataProvider<K, V> {
        V load(K key);
    }

    public CachedDataProxy(DataProvider<K, V> dataProvider) {
        this.dataProvider = dataProvider;
    }

    /**
     * Key üzrə məlumat əldə et
     * Əgər cache-də varsa onu qaytar, yoxdursa dataProvider-dan yüklə
     */
    public V get(K key) {
        if (cache.containsKey(key)) {
            return cache.get(key);
        }
        V value = dataProvider.load(key);
        cache.put(key, value);
        return value;
    }

    /**
     * Cache-i təmizlə
     */
    public void clearCache() {
        cache.clear();
    }
}
