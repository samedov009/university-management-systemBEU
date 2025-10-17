package proxies;

/**
 * LazyLoadingProxy
 * Əsl obyekt lazım olana qədər yüklənmir
 */
public class LazyLoadingProxy<T> {

    private final ObjectFactory<T> factory;
    private T realObject;

    /**
     * Factory interface
     */
    public interface ObjectFactory<T> {
        T create();
    }

    public LazyLoadingProxy(ObjectFactory<T> factory) {
        this.factory = factory;
    }

    /**
     * Əsl obyekt lazım olduqda yüklənir
     */
    public T get() {
        if (realObject == null) {
            realObject = factory.create();
        }
        return realObject;
    }
}
