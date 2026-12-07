package semester1.practice14;

import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Properties;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Практична робота №14: ієрархія реалізацій Map, Generics та оцінка складності (Big-O).
 * Допоміжні класи лежать у файлах Block2Models, Block3Generics, Block5Models цього ж пакета.
 */
public class Practice14 {

    public static void main(String[] args) throws Exception {
        Locale.setDefault(Locale.US);

        // Блок 1: HashMap, LinkedHashMap, TreeMap
        task1(); task2(); task3(); task4(); task5(); task6(); task7(); task8();
        // Блок 2: EnumMap, ConcurrentHashMap та інші реалізації
        task9(); task10(); task11(); task12(); task13(); task14(); task15(); task16();
        // Блок 3: Generics + Map
        task17(); task18(); task19(); task20(); task21(); task22(); task23(); task24();
        // Блок 4: Big-O
        task25(); task26(); task27(); task28(); task29(); task30(); task31(); task32();
        // Блок 5: комплексні задачі
        task33(); task34(); task35(); task36(); task37(); task38(); task39(); task40();
    }

    private static void header(int n, String title) {
        System.out.println("\n=== Завдання " + n + ": " + title + " ===");
    }

    // ------------------------------------------------------------------
    // БЛОК 1
    // ------------------------------------------------------------------

    static void task1() {
        header(1, "HashMap, LinkedHashMap, TreeMap: порядок ключів");
        String[] cities = {"Київ", "Львів", "Одеса", "Дніпро", "Харків", "Вінниця"};
        int[] population = {2950, 720, 1010, 980, 1420, 370};
        Map<String, Integer> hash = new HashMap<>();
        Map<String, Integer> linked = new LinkedHashMap<>();
        Map<String, Integer> tree = new TreeMap<>();
        for (int i = 0; i < cities.length; i++) {
            hash.put(cities[i], population[i]);
            linked.put(cities[i], population[i]);
            tree.put(cities[i], population[i]);
        }
        System.out.println("HashMap:       " + hash);
        System.out.println("LinkedHashMap: " + linked);
        System.out.println("TreeMap:       " + tree);
        // HashMap: порядок визначається хешами ключів, тому здається хаотичним і не гарантується.
        // LinkedHashMap: порядок додавання (Київ, Львів, Одеса, ...).
        // TreeMap: ключі впорядковані за природним порядком рядків (алфавіт).
    }

    static void task2() {
        header(2, "Три представлення Map: keySet, values, entrySet");
        Map<String, Double> prices = new LinkedHashMap<>();
        prices.put("Ноутбук", 28000.0);
        prices.put("Мишка", 650.0);
        prices.put("Монітор", 9400.0);
        prices.put("Клавіатура", 1800.0);
        prices.put("Навушники", 2300.0);
        System.out.println("keySet(): " + prices.keySet());
        double total = 0;
        for (double p : prices.values()) {
            total += p;
        }
        System.out.printf("values(): сумарна вартість = %.2f грн%n", total);
        Map.Entry<String, Double> max = null;
        for (Map.Entry<String, Double> e : prices.entrySet()) {
            if (max == null || e.getValue() > max.getValue()) {
                max = e;
            }
        }
        System.out.println("entrySet(): найдорожчий товар = " + max.getKey() + " (" + max.getValue() + ")");
        Object asObject = prices;
        System.out.println("map instanceof Map: " + (asObject instanceof Map)
                + ", instanceof Collection: " + (asObject instanceof java.util.Collection));
        // Collection<String> c = prices;  // помилка компіляції: Map не наслідує Collection
    }

    static void task3() {
        header(3, "LinkedHashMap з accessOrder = true");
        Map<String, String> accessMap = new LinkedHashMap<>(16, 0.75f, true);
        for (String page : new String[]{"home", "catalog", "cart", "profile"}) {
            accessMap.put(page, "page:" + page);
        }
        System.out.println("Початковий порядок: " + accessMap.keySet());
        accessMap.get("home");
        accessMap.get("catalog");
        System.out.println("Після get(home), get(catalog): " + accessMap.keySet());
        System.out.println("Найстаріший тепер: " + accessMap.keySet().iterator().next());
    }

    static void task4() {
        header(4, "Мінімальний LRU-кеш (removeEldestEntry)");
        Map<Integer, String> cache = new LinkedHashMap<>(16, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<Integer, String> eldest) {
                return size() > 3;
            }
        };
        cache.put(1, "A");
        cache.put(2, "B");
        cache.put(3, "C");
        cache.get(1); // «освіжаємо» ключ 1
        cache.put(4, "D");
        System.out.println("Після додавання ключа 4: " + cache + " (витіснено ключ 2: " + !cache.containsKey(2) + ")");
    }

    static void task5() {
        header(5, "Навігація у TreeMap");
        NavigableMap<Integer, String> timeline = new TreeMap<>();
        timeline.put(1995, "Java 1.0");
        timeline.put(2004, "Java 5 (Generics)");
        timeline.put(2014, "Java 8 (Lambdas)");
        timeline.put(2018, "Java 11 LTS");
        timeline.put(2021, "Java 17 LTS");
        timeline.put(2023, "Java 21 LTS");
        System.out.println("firstKey = " + timeline.firstKey() + ", lastKey = " + timeline.lastKey());
        System.out.println("floorKey(2015) = " + timeline.floorKey(2015) + ", ceilingKey(2015) = " + timeline.ceilingKey(2015));
        System.out.println("subMap(2004..2021): " + timeline.subMap(2004, true, 2021, true));
    }

    static void task6() {
        header(6, "TreeMap з власним Comparator");
        TreeMap<Integer, String> leaders = new TreeMap<>(Collections.reverseOrder());
        leaders.put(2400, "Анна");
        leaders.put(1500, "Богдан");
        leaders.put(2000, "Віра");
        leaders.put(1800, "Гліб");
        leaders.put(1200, "Дана");
        System.out.println("Таблиця лідерів: " + leaders);
        // при reverseOrder перший аргумент має бути БІЛЬШИМ: fromKey = 2000, toKey = 1500
        System.out.println("subMap(2000..1500): " + leaders.subMap(2000, true, 1500, true));
        TreeMap<String, Integer> byLength = new TreeMap<>(
                Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()));
        for (String w : new String[]{"banana", "fig", "apple", "kiwi", "date", "cherry"}) {
            byLength.put(w, w.length());
        }
        System.out.println("За довжиною, потім за алфавітом: " + byLength);
    }

    static void task7() {
        header(7, "Сучасні методи Map");
        Map<String, Integer> scores = new HashMap<>();
        scores.put("Анна", 90);
        scores.put("Богдан", 72);
        scores.put("Віра", 85);
        scores.put("Гліб", 64);
        System.out.println("getOrDefault(Анна, 0) = " + scores.getOrDefault("Анна", 0)
                + ", getOrDefault(Денис, 0) = " + scores.getOrDefault("Денис", 0));
        scores.putIfAbsent("Резерв", 50);
        Map<String, List<Integer>> grades = new HashMap<>();
        grades.computeIfAbsent("Анна", k -> new ArrayList<>()).add(5);
        grades.computeIfAbsent("Анна", k -> new ArrayList<>()).add(4);
        scores.replaceAll((k, v) -> Math.min(100, v + 5));
        System.out.println("Після бонусу +5 (максимум 100): " + new TreeMap<>(scores));
        System.out.println("Оцінки Анни: " + grades.get("Анна"));
    }

    static void task8() {
        header(8, "headMap, tailMap, descendingMap");
        NavigableMap<Double, String> tariffs = new TreeMap<>();
        double[] prices = {99.0, 149.0, 249.0, 399.0, 599.0, 899.0};
        String[] names = {"Старт", "Базовий", "Стандарт", "Преміум", "Бізнес", "Ультра"};
        for (int i = 0; i < prices.length; i++) {
            tariffs.put(prices[i], names[i]);
        }
        System.out.println("Бюджетні (< 300): " + tariffs.headMap(300.0, false));
        System.out.println("Преміум (>= 399): " + tariffs.tailMap(399.0, true));
        NavigableMap<Double, String> reversed = tariffs.descendingMap();
        System.out.println("descendingMap: " + reversed);
        reversed.put(199.0, "Оптимальний"); // змінюємо ЗВОРОТНЕ представлення...
        System.out.println("...а оригінал теж змінився: " + tariffs.containsKey(199.0) + " " + tariffs.keySet());
    }

    // ------------------------------------------------------------------
    // БЛОК 2
    // ------------------------------------------------------------------

    static void task9() {
        header(9, "EnumMap: статуси замовлень");
        EnumMap<OrderStatus, Integer> stats = new EnumMap<>(OrderStatus.class);
        for (OrderStatus s : OrderStatus.values()) {
            stats.put(s, 0);
        }
        OrderStatus[] orders = {OrderStatus.DELIVERED, OrderStatus.NEW, OrderStatus.SHIPPED, OrderStatus.NEW,
                OrderStatus.CANCELLED, OrderStatus.PROCESSING, OrderStatus.DELIVERED, OrderStatus.DELIVERED,
                OrderStatus.NEW, OrderStatus.SHIPPED};
        for (OrderStatus s : orders) {
            stats.merge(s, 1, Integer::sum);
        }
        System.out.println("Статистика (порядок = порядок enum): " + stats);
    }

    static void task10() {
        header(10, "EnumMap<DayOfWeek, ArrayList<String>>: розклад");
        EnumMap<DayOfWeek, ArrayList<String>> schedule = new EnumMap<>(DayOfWeek.class);
        schedule.computeIfAbsent(DayOfWeek.WEDNESDAY, d -> new ArrayList<>()).add("Алгоритми");
        schedule.computeIfAbsent(DayOfWeek.MONDAY, d -> new ArrayList<>()).add("Java");
        schedule.computeIfAbsent(DayOfWeek.FRIDAY, d -> new ArrayList<>()).add("Бази даних");
        schedule.computeIfAbsent(DayOfWeek.MONDAY, d -> new ArrayList<>()).add("Фізика");
        schedule.forEach((day, list) -> System.out.println("  " + day + ": " + list));
    }

    /** Завдання 11: перевірка правил для null у чотирьох реалізаціях. */
    static void testNullSupport() {
        System.out.printf("  %-18s | %-14s | %-14s%n", "Реалізація", "null-ключ", "null-значення");
        System.out.println("  -------------------+----------------+---------------");
        printNullRow("HashMap", new HashMap<>(), "A");
        printNullRow("TreeMap", new TreeMap<>(), "A");
        printNullRow("EnumMap", new EnumMap<>(DayOfWeek.class), DayOfWeek.MONDAY);
        printNullRow("ConcurrentHashMap", new ConcurrentHashMap<>(), "A");
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static void printNullRow(String name, Map map, Object validKey) {
        String keyResult;
        try {
            map.put(null, "значення");
            keyResult = "дозволено";
        } catch (NullPointerException e) {
            keyResult = "NPE";
        }
        String valueResult;
        try {
            map.put(validKey, null);
            valueResult = "дозволено";
        } catch (NullPointerException e) {
            valueResult = "NPE";
        }
        System.out.printf("  %-18s | %-14s | %-14s%n", name, keyResult, valueResult);
    }

    static void task11() {
        header(11, "Правила null у різних Map");
        testNullSupport();
    }

    static void task12() {
        header(12, "ConcurrentHashMap: putIfAbsent, merge, compute");
        ConcurrentHashMap<String, Integer> wordFreq = new ConcurrentHashMap<>();
        wordFreq.putIfAbsent("kotlin", 1);
        wordFreq.putIfAbsent("kotlin", 99); // уже є, не перезаписується
        System.out.println("kotlin після двох putIfAbsent: " + wordFreq.get("kotlin") + " (а не 99)");
        for (String tag : new String[]{"java", "map", "generics", "java", "big-o", "map", "java"}) {
            wordFreq.merge(tag, 1, Integer::sum);
        }
        wordFreq.compute("java", (k, v) -> v == null ? 0 : v * 10);
        System.out.println("Частоти: " + new TreeMap<>(wordFreq) + " (java: 3 * 10 = 30)");
    }

    static void task13() throws InterruptedException {
        header(13, "Properties, IdentityHashMap, WeakHashMap");
        Properties props = new Properties();
        props.setProperty("db.host", "localhost");
        props.setProperty("db.port", "5432");
        props.setProperty("app.mode", "dev");
        System.out.println("db.port = " + props.getProperty("db.port")
                + ", db.user = " + props.getProperty("db.user", "(за замовчуванням: root)"));

        Map<String, String> hash = new HashMap<>();
        Map<String, String> identity = new IdentityHashMap<>();
        String k1 = new String("KEY");
        String k2 = new String("KEY");
        hash.put(k1, "1");
        hash.put(k2, "2");
        identity.put(k1, "1");
        identity.put(k2, "2");
        System.out.println("HashMap (equals): size = " + hash.size() + ", IdentityHashMap (==): size = " + identity.size());

        // WeakHashMap: ключ тримається слабким посиланням. Якщо на ключ немає СИЛЬНИХ посилань,
        // збирач сміття може прибрати запис. Літерал "temp" лежить у String Pool, тому ключ живий.
        WeakHashMap<String, String> weak = new WeakHashMap<>();
        weak.put(new String("temp"), "прибереться GC");
        weak.put("temp", "літерал не прибереться");
        System.out.println("До System.gc(): size = " + weak.size());
        System.gc();
        Thread.sleep(200);
        System.out.println("Після System.gc(): size = " + weak.size() + " (точний результат залежить від GC)");
    }

    static void task14() {
        header(14, "Hashtable проти ConcurrentHashMap");
        Hashtable<String, Integer> table = new Hashtable<>();
        ConcurrentHashMap<String, Integer> chm = new ConcurrentHashMap<>();
        try {
            table.put(null, 1);
        } catch (NullPointerException e) {
            System.out.println("Hashtable: null-ключ -> NullPointerException");
        }
        try {
            chm.put("k", null);
        } catch (NullPointerException e) {
            System.out.println("ConcurrentHashMap: null-значення -> NullPointerException");
        }
        long t0 = System.nanoTime();
        for (int i = 0; i < 100_000; i++) {
            table.put("k" + i, i);
            table.get("k" + i);
        }
        long tableMs = (System.nanoTime() - t0) / 1_000_000;
        t0 = System.nanoTime();
        for (int i = 0; i < 100_000; i++) {
            chm.put("k" + i, i);
            chm.get("k" + i);
        }
        long chmMs = (System.nanoTime() - t0) / 1_000_000;
        System.out.println("100 000 put+get: Hashtable " + tableMs + " мс, ConcurrentHashMap " + chmMs + " мс");
        // Hashtable синхронізує КОЖЕН метод одним замком на всю таблицю, тому потоки чекають один одного.
        // ConcurrentHashMap блокує лише окремі кошики (і використовує CAS), тому масштабується краще.
    }

    static void task15() throws InterruptedException {
        header(15, "Багатопотоковий підрахунок у ConcurrentHashMap");
        ConcurrentHashMap<String, Integer> endpointHits = new ConcurrentHashMap<>();
        List<Thread> threads = new ArrayList<>();
        for (int t = 0; t < 4; t++) {
            Thread th = new Thread(() -> {
                for (int i = 0; i < 10_000; i++) {
                    endpointHits.merge("/api/orders", 1, Integer::sum);
                }
            });
            threads.add(th);
            th.start();
        }
        for (Thread th : threads) {
            th.join();
        }
        System.out.println("/api/orders = " + endpointHits.get("/api/orders") + " (очікується 40000)");
    }

    static void task16() {
        header(16, "Пастка змінного ключа");
        Map<MutableKey, String> map = new HashMap<>();
        MutableKey key = new MutableKey("A1");
        map.put(key, "значення");
        System.out.println("До зміни: get = " + map.get(key));
        key.setCode("B2");
        System.out.println("Після setCode(B2): get = " + map.get(key) + " (запис «загубився» у старому кошику), size = " + map.size());
        Map<ImmutableKey, String> safe = new HashMap<>();
        safe.put(new ImmutableKey("A1"), "значення");
        System.out.println("record як ключ: get(new ImmutableKey(A1)) = " + safe.get(new ImmutableKey("A1")));
    }

    // ------------------------------------------------------------------
    // БЛОК 3
    // ------------------------------------------------------------------

    static void task17() {
        header(17, "Repository<K, V>");
        Repository<Integer, String> students = new Repository<>();
        students.save(1, "Олена");
        students.save(2, "Максим");
        students.save(null, "ігнорується");
        System.out.println("Студенти: " + students.findAllSnapshot() + ", findById(2) = " + students.findById(2));
        students.findAllSnapshot().clear();
        System.out.println("Після clear() копії у репозиторії: " + students.size() + ", deleteById(1) = " + students.deleteById(1));
        Repository<String, Double> rates = new Repository<>();
        rates.save("USD", 41.2);
        rates.save("EUR", 44.8);
        System.out.println("Курси: " + rates.findAllSnapshot());
    }

    static void task18() {
        header(18, "invertMap");
        Map<String, String> groups = new LinkedHashMap<>();
        groups.put("Анна", "ІПЗ-11");
        groups.put("Богдан", "ІПЗ-12");
        groups.put("Віра", "ІПЗ-11");
        groups.put("Денис", "ІПЗ-12");
        System.out.println(groups + "\n  -> " + GenericMapUtils.invertMap(groups));
    }

    static void task19() {
        header(19, "<K extends Comparable<K>>");
        Map<String, Integer> byName = new HashMap<>(Map.of("Яна", 1, "Анна", 2, "Мирон", 3));
        Map<Integer, String> byId = new HashMap<>(Map.of(30, "c", 10, "a", 20, "b"));
        System.out.println("sortByKey(String): " + GenericMapUtils.sortByKey(byName) + ", max = " + GenericMapUtils.findMaxKey(byName));
        System.out.println("sortByKey(Integer): " + GenericMapUtils.sortByKey(byId) + ", max = " + GenericMapUtils.findMaxKey(byId));
    }

    static void task20() {
        header(20, "<V extends Number>");
        Map<String, Integer> sales = new LinkedHashMap<>();
        sales.put("Ноутбук", 12);
        sales.put("Мишка", 85);
        sales.put("Монітор", 30);
        Map<Integer, Double> payments = new LinkedHashMap<>();
        payments.put(101, 1500.5);
        payments.put(102, 320.0);
        payments.put(103, 7800.25);
        System.out.println("Сума продажів: " + GenericMapUtils.sumValues(sales) + ", найбільше: " + GenericMapUtils.findKeyWithMaxValue(sales));
        System.out.println("Сума транзакцій: " + GenericMapUtils.sumValues(payments) + ", найбільша: " + GenericMapUtils.findKeyWithMaxValue(payments));
    }

    static void task21() {
        header(21, "FrequencyCounter<T>");
        FrequencyCounter<String> words = new FrequencyCounter<>();
        for (String w : "to be or not to be".split(" ")) {
            words.record(w);
        }
        System.out.println("Слова: " + FrequencyCounter.toSortedMap(words) + ", count(to) = " + words.getCount("to"));
        System.out.println("Найчастіше слово (to і be мають по 2, повертається одне з лідерів): " + words.getMostFrequent());
        FrequencyCounter<Character> chars = new FrequencyCounter<>();
        for (char c : "hello world".replace(" ", "").toCharArray()) {
            chars.record(c);
        }
        System.out.println("Символи: " + FrequencyCounter.toSortedMap(chars) + ", найчастіший = '" + chars.getMostFrequent() + "'");
    }

    static void task22() {
        header(22, "Wildcards і PECS");
        Map<String, Integer> a = Map.of("x", 1);
        Map<Integer, Double> b = Map.of(7, 2.5);
        Map<DayOfWeek, Long> c = Map.of(DayOfWeek.MONDAY, 3L);
        GenericMapUtils.printNumericMap(a);
        GenericMapUtils.printNumericMap(b);
        GenericMapUtils.printNumericMap(c);
        Map<Object, Number> target = new LinkedHashMap<>();
        Map<String, Integer> source = new LinkedHashMap<>();
        source.put("one", 1);
        source.put("two", 2);
        GenericMapUtils.copyEntries(source, target);
        System.out.println("Map<String,Integer> скопійовано у Map<Object,Number>: " + target);
    }

    static void task23() {
        header(23, "mergeMaps з BinaryOperator");
        Map<String, Integer> s1 = new LinkedHashMap<>(Map.of("яблука", 5));
        s1.put("груші", 3);
        Map<String, Integer> s2 = new LinkedHashMap<>();
        s2.put("яблука", 4);
        s2.put("сливи", 7);
        System.out.println("Суми: " + GenericMapUtils.mergeMaps(s1, s2, Integer::sum));
        Map<String, String> t1 = new LinkedHashMap<>(Map.of("Анна", "Java"));
        Map<String, String> t2 = new LinkedHashMap<>(Map.of("Анна", "SQL"));
        System.out.println("Об'єднання рядків: " + GenericMapUtils.mergeMaps(t1, t2, (x, y) -> x + ", " + y));
    }

    static void task24() {
        header(24, "filterMap з Predicate");
        Map<String, Double> goods = new LinkedHashMap<>();
        goods.put("Ноутбук", 28000.0);
        goods.put("Мишка", 650.0);
        goods.put("Монітор", 9400.0);
        goods.put("Кабель", 120.0);
        Map<Integer, String> numbered = new LinkedHashMap<>();
        for (int i = 1; i <= 6; i++) {
            numbered.put(i, "item" + i);
        }
        System.out.println("Дорожче 500: " + GenericMapUtils.filterMap(goods, e -> e.getValue() > 500.0) + ", вихідна мапа має " + goods.size() + " записи");
        System.out.println("Парні ключі: " + GenericMapUtils.filterMap(numbered, e -> e.getKey() % 2 == 0));
    }

    // ------------------------------------------------------------------
    // БЛОК 4
    // ------------------------------------------------------------------

    static long opCounter;

    static int[] twoSumNaive(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                opCounter++;
                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return null;
    }

    static int[] twoSumFast(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            opCounter++;
            Integer j = seen.get(target - nums[i]);
            if (j != null) {
                return new int[]{j, i};
            }
            seen.put(nums[i], i);
        }
        return null;
    }

    static void task25() {
        header(25, "Two Sum: O(n^2) проти O(n)");
        int[] nums = new int[5_000];
        for (int i = 0; i < nums.length; i++) {
            nums[i] = i + 1;
        }
        int target = nums[4_998] + nums[4_999]; // єдина пара стоїть наприкінці
        opCounter = 0;
        int[] r1 = twoSumNaive(nums, target);
        long naiveOps = opCounter;
        opCounter = 0;
        int[] r2 = twoSumFast(nums, target);
        long fastOps = opCounter;
        System.out.println("Naive: індекси " + Arrays.toString(r1) + ", операцій: " + naiveOps);
        System.out.println("Fast:  індекси " + Arrays.toString(r2) + ", операцій: " + fastOps);
    }

    static void task26() {
        header(26, "Бенчмарк: ArrayList.contains проти HashMap.containsKey");
        List<Integer> list = new ArrayList<>();
        Map<Integer, Boolean> map = new HashMap<>();
        for (int i = 0; i < 50_000; i++) {
            list.add(i);
            map.put(i, true);
        }
        int found = 0;
        long t0 = System.nanoTime();
        for (int q = 0; q < 5_000; q++) {
            if (list.contains(25_000 + q)) {
                found++;
            }
            if (list.contains(100_000 + q)) { // відсутні значення
                found++;
            }
        }
        long listNs = System.nanoTime() - t0;
        t0 = System.nanoTime();
        for (int q = 0; q < 5_000; q++) {
            if (map.containsKey(25_000 + q)) {
                found++;
            }
            if (map.containsKey(100_000 + q)) {
                found++;
            }
        }
        long mapNs = System.nanoTime() - t0;
        System.out.printf("ArrayList: %.2f мс, HashMap: %.2f мс, прискорення ~ %.0f разів (знайдено %d)%n",
                listNs / 1e6, mapNs / 1e6, (double) listNs / Math.max(1, mapNs), found);
        System.out.println("O(m*n) проти O(m): кожен пошук у списку проходить до 50 000 елементів, у мапі це один кошик.");
    }

    static void task27() {
        header(27, "Перетин масивів: O(n*m) проти O(n+m)");
        int[] a = new int[20_000];
        int[] b = new int[20_000];
        for (int i = 0; i < a.length; i++) {
            a[i] = i * 2;
            b[i] = i * 3;
        }
        long t0 = System.nanoTime();
        int naive = 0;
        for (int x : a) {
            for (int y : b) {
                if (x == y) {
                    naive++;
                }
            }
        }
        long naiveMs = (System.nanoTime() - t0) / 1_000_000;
        t0 = System.nanoTime();
        Set<Integer> setB = new HashSet<>();
        for (int y : b) {
            setB.add(y);
        }
        int fast = 0;
        for (int x : a) {
            if (setB.contains(x)) {
                fast++;
            }
        }
        long fastMs = (System.nanoTime() - t0) / 1_000_000;
        System.out.println("Спільних ID: naive = " + naive + ", hash = " + fast + " (збігаються: " + (naive == fast) + ")");
        System.out.println("Час: naive " + naiveMs + " мс, hash " + fastMs + " мс");
    }

    static void task28() {
        header(28, "HashMap O(1) проти TreeMap O(log n)");
        int n = 100_000;
        Map<Integer, Integer> hash = new HashMap<>();
        Map<Integer, Integer> tree = new TreeMap<>();
        long t0 = System.nanoTime();
        for (int i = 0; i < n; i++) {
            hash.put(i, i);
        }
        long hashPut = System.nanoTime() - t0;
        t0 = System.nanoTime();
        for (int i = 0; i < n; i++) {
            tree.put(i, i);
        }
        long treePut = System.nanoTime() - t0;
        long sum = 0;
        t0 = System.nanoTime();
        for (int i = 0; i < n; i++) {
            sum += hash.get(i);
        }
        long hashGet = System.nanoTime() - t0;
        t0 = System.nanoTime();
        for (int i = 0; i < n; i++) {
            sum += tree.get(i);
        }
        long treeGet = System.nanoTime() - t0;
        System.out.printf("put: HashMap %.1f мс, TreeMap %.1f мс | get: HashMap %.1f мс, TreeMap %.1f мс (sum=%d)%n",
                hashPut / 1e6, treePut / 1e6, hashGet / 1e6, treeGet / 1e6, sum);
        System.out.println("Діапазон [1000; 1009] у TreeMap без сортування всієї мапи: "
                + ((TreeMap<Integer, Integer>) tree).subMap(1000, true, 1009, true).keySet());
        // HashMap швидший для точкового пошуку, а TreeMap ефективний для впорядкованих діапазонів (subMap).
    }

    static boolean areAnagrams(String a, String b) {
        if (a.length() != b.length()) {
            return false;
        }
        Map<Character, Integer> counts = new HashMap<>();
        for (char c : a.toCharArray()) {
            counts.merge(c, 1, Integer::sum);
        }
        for (char c : b.toCharArray()) {
            Integer n = counts.get(c);
            if (n == null) {
                return false;
            }
            if (n == 1) {
                counts.remove(c);
            } else {
                counts.put(c, n - 1);
            }
        }
        return counts.isEmpty();
    }

    static void task29() {
        header(29, "Анаграми за O(n)");
        String[][] pairs = {{"listen", "silent"}, {"літо", "тіло"}, {"hello", "world"}, {"aab", "abb"}};
        for (String[] p : pairs) {
            System.out.println("  (" + p[0] + ", " + p[1] + ") -> " + areAnagrams(p[0], p[1]));
        }
    }

    static long fibCalls;

    static long fibNaive(int n) {
        fibCalls++;
        return n < 2 ? n : fibNaive(n - 1) + fibNaive(n - 2);
    }

    static long fibMemo(int n, Map<Integer, Long> cache) {
        fibCalls++;
        if (n < 2) {
            return n;
        }
        Long cached = cache.get(n);
        if (cached != null) {
            return cached;
        }
        long value = fibMemo(n - 1, cache) + fibMemo(n - 2, cache);
        cache.put(n, value);
        return value;
    }

    static void task30() {
        header(30, "Фібоначчі: O(2^n) проти мемоїзації O(n)");
        fibCalls = 0;
        long t0 = System.nanoTime();
        long r1 = fibNaive(35);
        long naiveMs = (System.nanoTime() - t0) / 1_000_000;
        long naiveCalls = fibCalls;
        fibCalls = 0;
        t0 = System.nanoTime();
        long r2 = fibMemo(35, new HashMap<>());
        long memoMs = (System.nanoTime() - t0) / 1_000_000;
        System.out.println("fibNaive(35) = " + r1 + ", викликів: " + naiveCalls + ", час: " + naiveMs + " мс");
        System.out.println("fibMemo(35)  = " + r2 + ", викликів: " + fibCalls + ", час: " + memoMs + " мс");
    }

    static Character findFirstUniqueChar(String text) {
        Map<Character, Integer> counts = new LinkedHashMap<>();
        for (char c : text.toCharArray()) {
            counts.merge(c, 1, Integer::sum);
        }
        for (Map.Entry<Character, Integer> e : counts.entrySet()) {
            if (e.getValue() == 1) {
                return e.getKey();
            }
        }
        return null;
    }

    static void task31() {
        header(31, "Перший неповторюваний символ");
        for (String s : new String[]{"abacabad", "swiss", "aabb"}) {
            System.out.println("  \"" + s + "\" -> " + findFirstUniqueChar(s));
        }
    }

    static void task32() {
        header(32, "Прихований O(n) у containsValue та бінарний пошук");
        Map<Integer, String> map = new HashMap<>();
        for (int i = 0; i < 50_000; i++) {
            map.put(i, "VAL-" + i);
        }
        int found = 0;
        long t0 = System.nanoTime();
        for (int q = 0; q < 1_000; q++) {
            if (map.containsKey(49_000 + q)) {
                found++;
            }
        }
        long keyNs = System.nanoTime() - t0;
        t0 = System.nanoTime();
        for (int q = 0; q < 1_000; q++) {
            if (map.containsValue("VAL-" + (49_000 + q))) {
                found++;
            }
        }
        long valueNs = System.nanoTime() - t0;
        System.out.printf("1000 x containsKey: %.2f мс (O(1)), 1000 x containsValue: %.2f мс (O(n)), знайдено %d%n",
                keyNs / 1e6, valueNs / 1e6, found);

        int[] sorted = new int[1_000_000];
        for (int i = 0; i < sorted.length; i++) {
            sorted[i] = i * 2;
        }
        int target = 1_999_998; // останній елемент
        int linearSteps = 0;
        for (int v : sorted) {
            linearSteps++;
            if (v == target) {
                break;
            }
        }
        int low = 0, high = sorted.length - 1, binarySteps = 0;
        while (low <= high) {
            binarySteps++;
            int mid = (low + high) >>> 1;
            if (sorted[mid] == target) {
                break;
            } else if (sorted[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        System.out.println("Лінійний пошук: " + linearSteps + " кроків, бінарний: " + binarySteps
                + " кроків (Arrays.binarySearch -> індекс " + Arrays.binarySearch(sorted, target) + ")");
    }

    // ------------------------------------------------------------------
    // БЛОК 5
    // ------------------------------------------------------------------

    static Map<String, Set<Integer>> buildInvertedIndex(Map<Integer, String> documents) {
        Map<String, Set<Integer>> index = new HashMap<>();
        for (Map.Entry<Integer, String> doc : documents.entrySet()) {
            for (String word : doc.getValue().toLowerCase().split("[^\\p{L}\\p{N}]+")) {
                if (!word.isEmpty()) {
                    index.computeIfAbsent(word, w -> new TreeSet<>()).add(doc.getKey());
                }
            }
        }
        return index;
    }

    static Set<Integer> searchWord(Map<String, Set<Integer>> index, String word) {
        return index.getOrDefault(word.toLowerCase(), Collections.emptySet()); // O(1)
    }

    static void task33() {
        header(33, "Зворотний індекс документів");
        Map<Integer, String> docs = new LinkedHashMap<>();
        docs.put(1, "Java та Map у Java");
        docs.put(2, "HashMap швидкий, TreeMap відсортований");
        docs.put(3, "Map і Generics у Java");
        docs.put(4, "Big-O оцінює швидкість Map");
        Map<String, Set<Integer>> index = buildInvertedIndex(docs);
        for (String w : new String[]{"java", "map", "treemap", "python"}) {
            System.out.println("  \"" + w + "\" -> " + searchWord(index, w));
        }
    }

    static void task34() {
        header(34, "SimpleLruCache<K, V> з hits/misses");
        SimpleLruCache<String, String> cache = new SimpleLruCache<>(3);
        for (String key : new String[]{"A", "B", "A", "C", "D", "A"}) {
            String value = cache.fetch(key);
            System.out.println("  fetch(" + key + ") -> " + (value != null ? "HIT" : "MISS"));
            if (value == null) {
                cache.put(key, "дані-" + key); // «завантажуємо» відсутнє значення
            }
        }
        System.out.printf("hits = %d, misses = %d, hit rate = %.1f%%, у кеші: %s%n",
                cache.getHits(), cache.getMisses(), cache.getHitRate(), cache.keySet());
    }

    static void task35() {
        header(35, "EnumMap<Department, TreeMap<String, Double>>");
        EnumMap<Department, TreeMap<String, Double>> company = new EnumMap<>(Department.class);
        for (Department d : Department.values()) {
            company.put(d, new TreeMap<>());
        }
        company.get(Department.ENGINEERING).put("Шевченко", 85000.0);
        company.get(Department.DESIGN).put("Мельник", 52000.0);
        company.get(Department.ENGINEERING).put("Бойко", 92000.0);
        company.get(Department.MARKETING).put("Ткачук", 47000.0);
        company.get(Department.DESIGN).put("Коваль", 58000.0);
        company.get(Department.ENGINEERING).put("Лисенко", 78000.0);
        double budget = 0;
        for (Map.Entry<Department, TreeMap<String, Double>> e : company.entrySet()) {
            double payroll = 0;
            for (double s : e.getValue().values()) {
                payroll += s;
            }
            budget += payroll;
            System.out.printf("  %-12s %s, фонд оплати: %.2f грн%n", e.getKey(), e.getValue(), payroll);
        }
        System.out.printf("Загальний бюджет компанії: %.2f грн%n", budget);
    }

    static void task36() {
        header(36, "Безпечне очищення Map через Iterator");
        Map<String, Integer> sessions = new LinkedHashMap<>();
        sessions.put("tok-1", 5);
        sessions.put("tok-2", 45);
        sessions.put("tok-3", 12);
        sessions.put("tok-4", 90);
        sessions.put("tok-5", 31);
        sessions.put("tok-6", 2);
        try {
            for (String k : sessions.keySet()) {
                if (sessions.get(k) > 30) {
                    sessions.remove(k);
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("CME: remove() усередині for-each ламає обхід");
        }
        // після невдалої спроби перший прострочений запис уже міг зникнути, тому відновлюємо мапу з нуля
        sessions.clear();
        sessions.put("tok-1", 5);
        sessions.put("tok-2", 45);
        sessions.put("tok-3", 12);
        sessions.put("tok-4", 90);
        sessions.put("tok-5", 31);
        sessions.put("tok-6", 2);
        Iterator<Map.Entry<String, Integer>> it = sessions.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Integer> e = it.next();
            if (e.getValue() > 30) {
                System.out.println("  Видалено прострочену сесію " + e.getKey() + " (" + e.getValue() + " хв)");
                it.remove();
            }
        }
        System.out.println("Активні сесії: " + new TreeMap<>(sessions));
    }

    static void task37() {
        header(37, "ProductRegistry: HashMap + TreeMap");
        ProductRegistry registry = new ProductRegistry();
        registry.addProduct("A-100", 450.0);
        registry.addProduct("B-200", 799.0);
        registry.addProduct("C-300", 1200.0);
        registry.addProduct("D-400", 799.0); // та сама ціна, що й B-200
        registry.addProduct("E-500", 2999.0);
        registry.addProduct("F-600", 150.0);
        System.out.println("Ціна B-200 (O(1)): " + registry.getPrice("B-200") + ", ціна X-999: " + registry.getPrice("X-999"));
        System.out.println("Товари в діапазоні 500..1500: " + registry.findInRange(500.0, 1500.0));
    }

    static Map<String, List<String>> groupAnagrams(List<String> words) {
        Map<String, List<String>> groups = new HashMap<>();
        for (String w : words) {
            char[] chars = w.toCharArray();
            Arrays.sort(chars); // канонічний ключ: відсортовані літери
            groups.computeIfAbsent(new String(chars), k -> new ArrayList<>()).add(w);
        }
        return groups;
    }

    static void task38() {
        header(38, "Групування анаграм");
        Map<String, List<String>> groups = groupAnagrams(List.of("eat", "tea", "tan", "ate", "nat", "bat", "tab"));
        for (Map.Entry<String, List<String>> e : new TreeMap<>(groups).entrySet()) {
            System.out.println("  " + e.getKey() + " -> " + e.getValue());
        }
        System.out.println("Складність: O(n * k log k), де k це довжина найдовшого слова.");
    }

    static void task39() {
        header(39, "ConfigHub: EnumMap<Environment, ConcurrentHashMap>");
        ConfigHub hub = new ConfigHub();
        hub.setConfig(Environment.DEV, "db.url", "jdbc:h2:mem:dev");
        hub.setConfig(Environment.STAGE, "db.url", "jdbc:postgresql://stage:5432/app");
        hub.setConfig(Environment.PROD, "db.url", "jdbc:postgresql://prod:5432/app");
        hub.setConfig(Environment.PROD, "feature.beta", "false");
        hub.setConfig(Environment.DEV, "feature.beta", null); // ігнорується
        for (Environment env : Environment.values()) {
            System.out.println("  " + env + ": db.url = " + hub.getConfig(env, "db.url", "?")
                    + ", feature.beta = " + hub.getConfig(env, "feature.beta", "(не задано)"));
        }
        Properties copy = hub.exportAsProperties(Environment.PROD);
        copy.setProperty("db.url", "ЗЛАМАНО");
        System.out.println("Після зміни копії PROD db.url = " + hub.getConfig(Environment.PROD, "db.url", "?")
                + " (захисна копія працює), DEV не залежить від PROD: "
                + !hub.getConfig(Environment.DEV, "db.url", "?").equals(hub.getConfig(Environment.PROD, "db.url", "?")));
    }

    static void runFinalSummary() {
        Map<String, Integer> byInsertion = new LinkedHashMap<>();
        byInsertion.put("b", 2);
        byInsertion.put("a", 1);
        System.out.println("  1) LinkedHashMap: " + byInsertion + ", TreeMap: " + new TreeMap<>(byInsertion));
        EnumMap<OrderStatus, Integer> stats = new EnumMap<>(OrderStatus.class);
        stats.put(OrderStatus.SHIPPED, 1);
        stats.put(OrderStatus.NEW, 2);
        System.out.println("  2) EnumMap: " + stats);
        System.out.println("  3) Generics: sum = " + GenericMapUtils.sumValues(byInsertion)
                + ", invert = " + GenericMapUtils.invertMap(byInsertion));
        System.out.println("  4) Big-O: Two Sum fast за " + countOps() + " операцій");
    }

    private static long countOps() {
        opCounter = 0;
        twoSumFast(new int[]{1, 2, 3, 4}, 7);
        return opCounter;
    }

    static void task40() {
        header(40, "Фінальна збірка та Push у GitHub");
        runFinalSummary();
        System.out.println("Перевірка компіляції: Build -> Rebuild Project (проєкт без pom.xml, тому mvn не потрібен).");
        System.out.println("Далі в терміналі:");
        System.out.println("  git status");
        System.out.println("  git add src/semester1/practice14/");
        System.out.println("  git commit -m \"feat(practice14): complete 40 tasks on Map hierarchy, Generics and Big-O complexity\"");
        System.out.println("  git push");
    }
}
