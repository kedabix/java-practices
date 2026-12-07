package semester1.practice14;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.BinaryOperator;
import java.util.function.Predicate;

// =====================================================================
// БЛОК 3 (Завдання 17–24): Generics + Map
// =====================================================================

/** Завдання 17: узагальнений репозиторій на LinkedHashMap. */
class Repository<K, V> {
    private final Map<K, V> storage = new LinkedHashMap<>();

    public void save(K id, V entity) {
        if (id != null && entity != null) {
            storage.put(id, entity);
        }
    }

    public V findById(K id) {
        return storage.get(id);
    }

    public boolean deleteById(K id) {
        return storage.remove(id) != null;
    }

    /** Захисна копія: зовнішній код не бачить і не змінює внутрішню мапу. */
    public Map<K, V> findAllSnapshot() {
        return new LinkedHashMap<>(storage);
    }

    public int size() {
        return storage.size();
    }
}

/** Завдання 21: універсальний лічильник частот. */
class FrequencyCounter<T> {
    private final Map<T, Integer> counts = new HashMap<>();

    public void record(T item) {
        counts.merge(item, 1, Integer::sum);
    }

    public int getCount(T item) {
        return counts.getOrDefault(item, 0);
    }

    public T getMostFrequent() {
        T best = null;
        int bestCount = 0;
        for (Map.Entry<T, Integer> e : counts.entrySet()) {
            if (e.getValue() > bestCount) {
                best = e.getKey();
                bestCount = e.getValue();
            }
        }
        return best;
    }

    public Map<T, Integer> snapshot() {
        return new HashMap<>(counts);
    }

    /** Статичний хелпер: відсортована копія частот, працює лише для T extends Comparable. */
    public static <T extends Comparable<T>> TreeMap<T, Integer> toSortedMap(FrequencyCounter<T> counter) {
        return new TreeMap<>(counter.counts);
    }
}

/** Завдання 18–20, 22–24: набір узагальнених методів для роботи з Map. */
final class GenericMapUtils {
    private GenericMapUtils() {
    }

    /** Завдання 18: інвертування мапи, ключами стають значення, а значеннями списки старих ключів. */
    public static <K, V> Map<V, List<K>> invertMap(Map<K, V> source) {
        Map<V, List<K>> result = new LinkedHashMap<>();
        for (Map.Entry<K, V> e : source.entrySet()) {
            result.computeIfAbsent(e.getValue(), v -> new ArrayList<>()).add(e.getKey());
        }
        return result;
    }

    /** Завдання 19: сортування будь-якої мапи за ключем. */
    public static <K extends Comparable<K>, V> TreeMap<K, V> sortByKey(Map<K, V> input) {
        return new TreeMap<>(input);
    }

    public static <K extends Comparable<K>, V> K findMaxKey(Map<K, V> map) {
        K max = null;
        for (K key : map.keySet()) {
            if (max == null || key.compareTo(max) > 0) {
                max = key;
            }
        }
        return max;
    }

    /** Завдання 20: сума будь-яких числових значень. */
    public static <K, V extends Number> double sumValues(Map<K, V> map) {
        double sum = 0;
        for (V value : map.values()) {
            sum += value.doubleValue();
        }
        return sum;
    }

    public static <K, V extends Number> K findKeyWithMaxValue(Map<K, V> map) {
        K bestKey = null;
        double best = Double.NEGATIVE_INFINITY;
        for (Map.Entry<K, V> e : map.entrySet()) {
            if (e.getValue().doubleValue() > best) {
                best = e.getValue().doubleValue();
                bestKey = e.getKey();
            }
        }
        return bestKey;
    }

    /** Завдання 22: wildcard-метод читає будь-яку мапу з числовими значеннями. */
    public static void printNumericMap(Map<?, ? extends Number> map) {
        for (Map.Entry<?, ? extends Number> e : map.entrySet()) {
            System.out.println("    " + e.getKey() + " -> " + e.getValue() + " (як double: " + e.getValue().doubleValue() + ")");
        }
    }

    /** Завдання 22: PECS, source ПОСТАЧАЄ (extends), target ПРИЙМАЄ (super). */
    public static <K, V> void copyEntries(Map<? extends K, ? extends V> source, Map<? super K, ? super V> target) {
        for (Map.Entry<? extends K, ? extends V> e : source.entrySet()) {
            target.put(e.getKey(), e.getValue());
        }
    }

    /** Завдання 23: злиття двох мап з розв'язанням конфліктів. */
    public static <K, V> Map<K, V> mergeMaps(Map<K, V> first, Map<K, V> second, BinaryOperator<V> resolver) {
        Map<K, V> result = new LinkedHashMap<>(first);
        for (Map.Entry<K, V> e : second.entrySet()) {
            result.merge(e.getKey(), e.getValue(), resolver);
        }
        return result;
    }

    /** Завдання 24: фільтрація за довільною умовою, вихідна мапа не змінюється. */
    public static <K, V> Map<K, V> filterMap(Map<K, V> source, Predicate<Map.Entry<K, V>> condition) {
        Map<K, V> result = new LinkedHashMap<>();
        for (Map.Entry<K, V> e : source.entrySet()) {
            if (condition.test(e)) {
                result.put(e.getKey(), e.getValue());
            }
        }
        return result;
    }
}
