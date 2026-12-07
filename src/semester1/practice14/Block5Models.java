package semester1.practice14;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Properties;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;

// =====================================================================
// БЛОК 5 (Завдання 33–40): комплексні прикладні класи
// =====================================================================

/** Завдання 34: LRU-кеш з лічильниками влучань і промахів. */
class SimpleLruCache<K, V> extends LinkedHashMap<K, V> {
    private final int maxCapacity;
    private int hits;
    private int misses;

    public SimpleLruCache(int maxCapacity) {
        super(16, 0.75f, true); // accessOrder = true: get() «освіжає» запис
        this.maxCapacity = maxCapacity;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        return size() > maxCapacity;
    }

    /** Читання з обліком статистики. */
    public V fetch(K key) {
        V value = get(key);
        if (value != null) {
            hits++;
        } else {
            misses++;
        }
        return value;
    }

    public int getHits() {
        return hits;
    }

    public int getMisses() {
        return misses;
    }

    public double getHitRate() {
        int total = hits + misses;
        return total == 0 ? 0.0 : 100.0 * hits / total;
    }
}

/** Завдання 35. */
enum Department {
    ENGINEERING, DESIGN, MARKETING
}

/** Завдання 37: HashMap (пошук O(1)) + TreeMap (діапазони O(log n)) завжди оновлюються разом. */
class ProductRegistry {
    private final Map<String, Double> productPrices = new HashMap<>();
    private final NavigableMap<Double, List<String>> priceIndex = new TreeMap<>();

    public void addProduct(String sku, double price) {
        if (sku == null || sku.isBlank() || price <= 0) {
            return;
        }
        Double old = productPrices.put(sku, price);
        if (old != null) { // товар уже був: прибираємо його зі старої цінової позиції
            removeFromIndex(old, sku);
        }
        priceIndex.computeIfAbsent(price, p -> new ArrayList<>()).add(sku);
    }

    private void removeFromIndex(double price, String sku) {
        List<String> list = priceIndex.get(price);
        if (list != null) {
            list.remove(sku);
            if (list.isEmpty()) {
                priceIndex.remove(price);
            }
        }
    }

    public double getPrice(String sku) {
        return productPrices.getOrDefault(sku, -1.0);
    }

    /** Усі артикули з ціною в діапазоні [min; max], відсортовані за ціною. */
    public List<String> findInRange(double minPrice, double maxPrice) {
        List<String> result = new ArrayList<>();
        for (List<String> skus : priceIndex.subMap(minPrice, true, maxPrice, true).values()) {
            List<String> sorted = new ArrayList<>(skus);
            Collections.sort(sorted);
            result.addAll(sorted);
        }
        return result;
    }
}

/** Завдання 39. */
enum Environment {
    DEV, STAGE, PROD
}

/** Завдання 39: окремі налаштування для кожного середовища. */
class ConfigHub {
    private final EnumMap<Environment, ConcurrentHashMap<String, String>> configs = new EnumMap<>(Environment.class);

    public ConfigHub() {
        for (Environment env : Environment.values()) {
            configs.put(env, new ConcurrentHashMap<>());
        }
    }

    public void setConfig(Environment env, String key, String value) {
        if (env == null || key == null || value == null) {
            return; // ConcurrentHashMap не приймає null, перевіряємо заздалегідь
        }
        configs.get(env).put(key, value);
    }

    public String getConfig(Environment env, String key, String fallback) {
        if (env == null || key == null) {
            return fallback;
        }
        return configs.get(env).getOrDefault(key, fallback);
    }

    /** Захисна копія у вигляді Properties. */
    public Properties exportAsProperties(Environment env) {
        Properties props = new Properties();
        props.putAll(configs.get(env));
        return props;
    }
}
