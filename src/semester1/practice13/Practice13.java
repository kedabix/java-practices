package semester1.practice13;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Практична робота №13: колекція Map у Java (основний акцент: HashMap).
 * Допоміжні класи лежать у файлі Practice13Models.java цього ж пакета.
 */
public class Practice13 {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        // Блок 1: основи HashMap
        task1(); task2(); task3(); task4(); task5(); task6();
        // Блок 2: обхід та безпечне видалення
        task7(); task8(); task9(); task10(); task11(); task12();
        // Блок 3: класичні патерни (частоти, аналітика, об'єднання)
        task13(); task14(); task15(); task16(); task17(); task18();
        // Блок 4: HashMap + ООП
        task19(); task20(); task21(); task22(); task23(); task24();
        // Блок 5: вкладені колекції та прикладні задачі
        task25(); task26(); task27(); task28(); task29(); task30();
    }

    private static void header(int n, String title) {
        System.out.println("\n=== Завдання " + n + ": " + title + " ===");
    }

    // ------------------------------------------------------------------
    // БЛОК 1
    // ------------------------------------------------------------------

    static void task1() {
        header(1, "Телефонна книга");
        HashMap<String, String> phoneBook = new HashMap<>();
        phoneBook.put("Олег", "050-111-11-11");
        phoneBook.put("Анна", "067-222-22-22");
        phoneBook.put("Максим", "063-333-33-33");
        phoneBook.put("Ірина", "093-444-44-44");
        System.out.println("Номер Анни: " + phoneBook.get("Анна"));
        System.out.println("Номер Тараса: " + phoneBook.get("Тарас") + " (null: такого ключа немає)");
        phoneBook.put("Олег", "050-999-99-99"); // put() за існуючим ключем оновлює значення
        phoneBook.remove("Максим");
        System.out.println("Розмір: " + phoneBook.size() + ", вміст: " + phoneBook);
    }

    static double convertToUah(HashMap<String, Double> rates, String currency, double amount) {
        if (!rates.containsKey(currency)) {
            System.out.println("  Попередження: валюти " + currency + " немає в довіднику");
            return 0.0;
        }
        return amount * rates.get(currency);
    }

    static void task2() {
        header(2, "getOrDefault, containsKey, containsValue");
        HashMap<String, Double> rates = new HashMap<>();
        rates.put("USD", 41.2);
        rates.put("EUR", 44.8);
        rates.put("GBP", 52.1);
        System.out.printf("100 USD = %.2f грн%n", convertToUah(rates, "USD", 100));
        System.out.printf("50 PLN = %.2f грн%n", convertToUah(rates, "PLN", 50));
        System.out.println("getOrDefault(PLN, 0.0) = " + rates.getOrDefault("PLN", 0.0));
        System.out.println("containsValue(44.8) = " + rates.containsValue(44.8));
    }

    static void task3() {
        header(3, "put, putIfAbsent, replace");
        HashMap<String, String> settings = new HashMap<>();
        settings.put("theme", "dark");
        settings.put("lang", "uk");
        System.out.println("putIfAbsent(theme, light) -> " + settings.putIfAbsent("theme", "light") + " (ключ уже є, не змінено)");
        System.out.println("putIfAbsent(fontSize, 14) -> " + settings.putIfAbsent("fontSize", "14") + " (null: додано)");
        System.out.println("replace(lang, en) -> " + settings.replace("lang", "en") + " (повернуто старе значення)");
        System.out.println("replace(missingKey, 123) -> " + settings.replace("missingKey", "123") + " (ключа немає, нічого не додано)");
        System.out.println("Стан мапи: " + settings);
    }

    static String translate(HashMap<String, String> dict, String word) {
        if (word == null) {
            return "Невідомо";
        }
        String normalized = word.trim().toLowerCase();
        return dict.getOrDefault(normalized, "Переклад не знайдено");
    }

    static void task4() {
        header(4, "Міні-перекладач");
        HashMap<String, String> dict = new HashMap<>();
        dict.put("apple", "яблуко");
        dict.put("book", "книга");
        dict.put("house", "будинок");
        dict.put("water", "вода");
        dict.put("sun", "сонце");
        dict.put("tree", "дерево");
        for (String w : new String[]{"Apple", "  BOOK  ", "unknown", null}) {
            System.out.println("\"" + w + "\" -> " + translate(dict, w));
        }
    }

    static String login(HashMap<String, String> db, String user, String pass) {
        if (!db.containsKey(user)) {
            return "Користувача не знайдено";
        }
        if (db.get(user).equals(pass)) {
            return "Вхід успішний";
        }
        return "Невірний пароль";
    }

    static void task5() {
        header(5, "Авторизація");
        HashMap<String, String> credentials = new HashMap<>();
        credentials.put("admin", "root123");
        credentials.put("olena", "qwerty");
        credentials.put("max", "pass2026");
        credentials.put("ira", "ira_secret");
        System.out.println("admin / root123:  " + login(credentials, "admin", "root123"));
        System.out.println("olena / wrong:    " + login(credentials, "olena", "wrong"));
        System.out.println("ghost / anything: " + login(credentials, "ghost", "anything"));
    }

    static void addPoints(HashMap<String, Integer> map, String client, int points) {
        if (points > 0) {
            map.put(client, map.getOrDefault(client, 0) + points);
        }
    }

    static boolean spendPoints(HashMap<String, Integer> map, String client, int cost) {
        int balance = map.getOrDefault(client, 0);
        if (cost <= 0 || balance < cost) {
            return false;
        }
        map.put(client, balance - cost);
        return true;
    }

    static void task6() {
        header(6, "Бонусні бали у кав'ярні");
        HashMap<String, Integer> bonuses = new HashMap<>();
        addPoints(bonuses, "Оля", 50);
        addPoints(bonuses, "Оля", 30);
        addPoints(bonuses, "Тарас", 10);
        addPoints(bonuses, "Тарас", -5); // ігнорується
        System.out.println("Після нарахування: " + bonuses);
        System.out.println("Оля списує 60: " + spendPoints(bonuses, "Оля", 60));
        System.out.println("Тарас списує 60: " + spendPoints(bonuses, "Тарас", 60) + " (не вистачає балів)");
        System.out.println("Підсумок: " + bonuses);
    }

    // ------------------------------------------------------------------
    // БЛОК 2
    // ------------------------------------------------------------------

    static void task7() {
        header(7, "Три способи обходу HashMap");
        HashMap<String, Integer> grades = new HashMap<>();
        grades.put("Java", 95);
        grades.put("Алгоритми", 82);
        grades.put("Бази даних", 89);
        grades.put("Фізика", 70);
        grades.put("Математика", 77);
        System.out.println("keySet(): " + grades.keySet());
        int sum = 0;
        for (int v : grades.values()) {
            sum += v;
        }
        System.out.printf("values(): сума = %d, середній бал = %.2f%n", sum, (double) sum / grades.size());
        System.out.println("entrySet():");
        for (Map.Entry<String, Integer> e : grades.entrySet()) {
            System.out.println("  " + e.getKey() + ": " + e.getValue());
        }
    }

    static void task8() {
        header(8, "Найдорожча та найдешевша страва");
        HashMap<String, Double> menu = new HashMap<>();
        menu.put("Борщ", 120.0);
        menu.put("Вареники", 95.5);
        menu.put("Котлета по-київськи", 210.0);
        menu.put("Салат Цезар", 150.0);
        menu.put("Чай", 30.0);
        menu.put("Тірамісу", 130.0);
        String maxName = null, minName = null;
        double max = Double.NEGATIVE_INFINITY, min = Double.POSITIVE_INFINITY, sum = 0;
        for (Map.Entry<String, Double> e : menu.entrySet()) {
            if (e.getValue() > max) {
                max = e.getValue();
                maxName = e.getKey();
            }
            if (e.getValue() < min) {
                min = e.getValue();
                minName = e.getKey();
            }
            sum += e.getValue();
        }
        System.out.printf("Найдорожча: %s (%.2f), найдешевша: %s (%.2f), середня ціна: %.2f%n",
                maxName, max, minName, min, sum / menu.size());
    }

    static void applyPercentChange(HashMap<String, Double> prices, double percent) {
        for (Map.Entry<String, Double> e : prices.entrySet()) {
            e.setValue(e.getValue() * (1 + percent / 100.0));
        }
    }

    static void task9() {
        header(9, "Масове оновлення цін");
        HashMap<String, Double> prices = new HashMap<>();
        prices.put("Хліб", 40.0);
        prices.put("Молоко", 50.0);
        prices.put("Сир", 200.0);
        prices.put("Кава", 300.0);
        prices.put("Яйця", 80.0);
        applyPercentChange(prices, 10);
        System.out.println("+10%: " + roundedCopy(prices));
        applyPercentChange(prices, -5);
        System.out.println("-5%:  " + roundedCopy(prices));
    }

    private static Map<String, String> roundedCopy(HashMap<String, Double> prices) {
        Map<String, String> result = new java.util.TreeMap<>();
        prices.forEach((k, v) -> result.put(k, String.format("%.2f", v)));
        return result;
    }

    static void task10() {
        header(10, "ConcurrentModificationException і Iterator");
        HashMap<String, Integer> stock = new HashMap<>();
        stock.put("Ноутбук", 5);
        stock.put("Мишка", 0);
        stock.put("Клавіатура", 12);
        stock.put("Монітор", 0);
        stock.put("Кабель", 30);
        stock.put("Колонки", 7);
        try {
            for (String k : stock.keySet()) {
                if (stock.get(k) <= 0) {
                    stock.remove(k); // зміна мапи повз ітератор
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("Перехоплено CME: remove() у циклі for-each по keySet()");
        }
        // після невдалої спроби деякі елементи могли встигнути видалитись, тому беремо чисту мапу
        stock.put("Мишка", 0);
        stock.put("Монітор", 0);
        Iterator<Map.Entry<String, Integer>> it = stock.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue() <= 0) {
                it.remove();
            }
        }
        System.out.println("Після очищення через Iterator (залишок <= 0 видалено): " + new java.util.TreeMap<>(stock));
    }

    static HashMap<String, Integer> filterPassed(HashMap<String, Integer> all, int minScore) {
        HashMap<String, Integer> passed = new HashMap<>();
        for (Map.Entry<String, Integer> e : all.entrySet()) {
            if (e.getValue() >= minScore) {
                passed.put(e.getKey(), e.getValue());
            }
        }
        return passed;
    }

    static void task11() {
        header(11, "Фільтрація студентів за балом");
        HashMap<String, Integer> results = new HashMap<>();
        results.put("Коваль", 85);
        results.put("Мельник", 52);
        results.put("Шевчук", 91);
        results.put("Бойко", 60);
        results.put("Ткачук", 47);
        results.put("Кравчук", 74);
        results.put("Олійник", 59);
        HashMap<String, Integer> passed = filterPassed(results, 60);
        System.out.println("Вихідна мапа: " + results.size() + " студентів (не змінена)");
        System.out.println("Склали (>= 60): " + new java.util.TreeMap<>(passed));
    }

    static ArrayList<String> findCitiesByCountry(HashMap<String, String> map, String targetCountry) {
        ArrayList<String> cities = new ArrayList<>();
        for (Map.Entry<String, String> e : map.entrySet()) {
            if (e.getValue().equals(targetCountry)) {
                cities.add(e.getKey());
            }
        }
        Collections.sort(cities);
        return cities;
    }

    static void task12() {
        header(12, "Усі ключі за значенням");
        HashMap<String, String> countryByCity = new HashMap<>();
        countryByCity.put("Київ", "Україна");
        countryByCity.put("Львів", "Україна");
        countryByCity.put("Варшава", "Польща");
        countryByCity.put("Краків", "Польща");
        countryByCity.put("Берлін", "Німеччина");
        System.out.println("Україна: " + findCitiesByCountry(countryByCity, "Україна"));
        System.out.println("Польща: " + findCitiesByCountry(countryByCity, "Польща"));
    }

    // ------------------------------------------------------------------
    // БЛОК 3
    // ------------------------------------------------------------------

    static void task13() {
        header(13, "Частота слів");
        String sentence = "Java це мова і Java це інструмент і Java це круто";
        HashMap<String, Integer> freq = new HashMap<>();
        for (String w : sentence.toLowerCase().split(" ")) {
            freq.put(w, freq.getOrDefault(w, 0) + 1);
        }
        String best = null;
        int bestCount = 0;
        for (Map.Entry<String, Integer> e : freq.entrySet()) {
            // за рівної частоти обираємо слово за алфавітом, щоб результат був стабільним
            if (e.getValue() > bestCount || (e.getValue() == bestCount && e.getKey().compareTo(best) < 0)) {
                best = e.getKey();
                bestCount = e.getValue();
            }
        }
        System.out.println("Таблиця частот: " + new java.util.TreeMap<>(freq));
        System.out.println("Найчастіше слово: \"" + best + "\" (" + bestCount + " разів)");
    }

    static HashMap<Character, Integer> countChars(String text) {
        HashMap<Character, Integer> counts = new HashMap<>();
        for (char c : text.toLowerCase().toCharArray()) {
            if (c == ' ') {
                continue;
            }
            counts.put(c, counts.getOrDefault(c, 0) + 1);
        }
        return counts;
    }

    static boolean areAnagrams(String a, String b) {
        return countChars(a).equals(countChars(b));
    }

    static void task14() {
        header(14, "Частота літер та анаграми");
        System.out.println("Літери у \"Java\": " + new java.util.TreeMap<>(countChars("Java")));
        String[][] pairs = {{"listen", "silent"}, {"Java", "avaj"}, {"hello", "world"}};
        for (String[] p : pairs) {
            System.out.println("(" + p[0] + ", " + p[1] + ") -> анаграми: " + areAnagrams(p[0], p[1]));
        }
    }

    static void task15() {
        header(15, "Голосування за старосту");
        ArrayList<String> ballots = new ArrayList<>(Arrays.asList(
                "Олена", "Максим", "Олена", "Ірина", "Олена", "Максим",
                "Олена", "Ірина", "Максим", "Олена", "Ірина", "Олена"));
        HashMap<String, Integer> tally = new HashMap<>();
        for (String b : ballots) {
            tally.put(b, tally.getOrDefault(b, 0) + 1);
        }
        String winner = null;
        int max = 0;
        for (Map.Entry<String, Integer> e : tally.entrySet()) {
            System.out.printf("  %-7s %d голосів (%.1f%%)%n", e.getKey(), e.getValue(), 100.0 * e.getValue() / ballots.size());
            if (e.getValue() > max) {
                max = e.getValue();
                winner = e.getKey();
            }
        }
        System.out.println("Переможець: " + winner);
    }

    static void task16() {
        header(16, "Продажі за категоріями");
        String[] categories = {"Їжа", "Техніка", "Їжа", "Одяг", "Техніка", "Їжа"};
        double[] amounts = {250.0, 12000.0, 180.5, 1500.0, 4500.0, 320.0};
        HashMap<String, Double> totalByCategory = new HashMap<>();
        for (int i = 0; i < categories.length; i++) {
            totalByCategory.put(categories[i], totalByCategory.getOrDefault(categories[i], 0.0) + amounts[i]);
        }
        String top = null;
        double topSum = -1;
        for (Map.Entry<String, Double> e : totalByCategory.entrySet()) {
            System.out.printf("  %-8s %.2f грн%n", e.getKey(), e.getValue());
            if (e.getValue() > topSum) {
                topSum = e.getValue();
                top = e.getKey();
            }
        }
        System.out.printf("Найбільші витрати: %s (%.2f грн)%n", top, topSum);
    }

    static HashMap<String, Integer> mergeStocks(HashMap<String, Integer> a, HashMap<String, Integer> b) {
        HashMap<String, Integer> merged = new HashMap<>(a);
        for (Map.Entry<String, Integer> e : b.entrySet()) {
            merged.put(e.getKey(), merged.getOrDefault(e.getKey(), 0) + e.getValue());
        }
        return merged;
    }

    static void task17() {
        header(17, "Об'єднання двох складів");
        HashMap<String, Integer> a = new HashMap<>();
        a.put("Ноутбук", 5);
        a.put("Мишка", 20);
        a.put("Монітор", 8);
        HashMap<String, Integer> b = new HashMap<>();
        b.put("Мишка", 15);
        b.put("Монітор", 2);
        b.put("Принтер", 4);
        HashMap<String, Integer> merged = mergeStocks(a, b);
        System.out.println("Склад A (не змінено): " + new java.util.TreeMap<>(a));
        System.out.println("Склад B (не змінено): " + new java.util.TreeMap<>(b));
        System.out.println("Об'єднано:            " + new java.util.TreeMap<>(merged));
    }

    static boolean canFulfillOrder(HashMap<String, Integer> warehouse, HashMap<String, Integer> order) {
        boolean ok = true;
        for (Map.Entry<String, Integer> e : order.entrySet()) {
            int have = warehouse.getOrDefault(e.getKey(), 0);
            if (have < e.getValue()) {
                System.out.println("  Не вистачає: " + e.getKey() + " (потрібно " + e.getValue() + ", є " + have + ")");
                ok = false;
            }
        }
        if (ok) {
            for (Map.Entry<String, Integer> e : order.entrySet()) {
                warehouse.put(e.getKey(), warehouse.get(e.getKey()) - e.getValue());
            }
        }
        return ok;
    }

    static void task18() {
        header(18, "Кошик проти складу");
        HashMap<String, Integer> warehouse = new HashMap<>();
        warehouse.put("Ноутбук", 5);
        warehouse.put("Мишка", 10);
        warehouse.put("Клавіатура", 3);
        HashMap<String, Integer> order1 = new HashMap<>();
        order1.put("Ноутбук", 2);
        order1.put("Мишка", 4);
        System.out.println("Замовлення 1 виконано: " + canFulfillOrder(warehouse, order1)
                + ", залишки: " + new java.util.TreeMap<>(warehouse));
        HashMap<String, Integer> order2 = new HashMap<>();
        order2.put("Клавіатура", 5);
        order2.put("Принтер", 1);
        System.out.println("Замовлення 2 виконано: " + canFulfillOrder(warehouse, order2));
    }

    // ------------------------------------------------------------------
    // БЛОК 4
    // ------------------------------------------------------------------

    static void task19() {
        header(19, "Довідник студентів");
        HashMap<String, Student> registry = new HashMap<>();
        for (Student s : List.of(new Student("ST-101", "Олена Бойко", 88.0), new Student("ST-102", "Максим Лис", 54.5),
                new Student("ST-103", "Ірина Мазур", 91.2), new Student("ST-104", "Тарас Кім", 58.0))) {
            registry.put(s.getId(), s);
        }
        Student found = registry.get("ST-102");
        System.out.println("Знайдено: " + found);
        found.setGpa(61.0);
        System.out.println("Після оновлення gpa: " + registry.get("ST-102"));
        Iterator<Map.Entry<String, Student>> it = registry.entrySet().iterator();
        while (it.hasNext()) {
            Student s = it.next().getValue();
            if (s.getGpa() < 60.0) {
                System.out.println("  Відраховано: " + s);
                it.remove();
            }
        }
        System.out.println("Студентів залишилось: " + registry.size());
    }

    static void task20() {
        header(20, "Власний клас як ключ (Point2D)");
        HashMap<Point2D, String> mapCells = new HashMap<>();
        mapCells.put(new Point2D(0, 0), "Ліс");
        mapCells.put(new Point2D(1, 4), "Річка");
        mapCells.put(new Point2D(2, 3), "Місто");
        mapCells.put(new Point2D(5, 5), "Ліс");
        System.out.println("Клітинка (2; 3): " + mapCells.get(new Point2D(2, 3)));
        System.out.println("Клітинка (9; 9): " + mapCells.getOrDefault(new Point2D(9, 9), "невідомо"));
    }

    static void task21() {
        header(21, "ConfigManager із захисною копією");
        ConfigManager cfg = new ConfigManager();
        cfg.setParam("theme", "dark");
        cfg.setParam("lang", "uk");
        cfg.setParam("", "ігнорується");
        cfg.setParam(null, "ігнорується");
        HashMap<String, String> copy = cfg.getAllParamsCopy();
        copy.clear();
        System.out.println("Розмір копії після clear(): " + copy.size() + ", у ConfigManager: " + cfg.size());
        System.out.println("getParam(theme): " + cfg.getParam("theme", "light") + ", getParam(font): " + cfg.getParam("font", "14"));
    }

    static void task22() {
        header(22, "Інтернет-магазин: StoreCatalog + Product");
        StoreCatalog catalog = new StoreCatalog();
        System.out.println("addProduct SKU-1: " + catalog.addProduct(new Product("SKU-1", "Ноутбук", 28000)));
        System.out.println("addProduct SKU-2: " + catalog.addProduct(new Product("SKU-2", "Мишка", 600)));
        System.out.println("addProduct SKU-3: " + catalog.addProduct(new Product("SKU-3", "Монітор", 9500)));
        System.out.println("addProduct SKU-1 (дубль): " + catalog.addProduct(new Product("SKU-1", "Інший", 1)));
        System.out.println("findBySku(SKU-2): " + catalog.findBySku("SKU-2"));
        System.out.printf("Середня ціна: %.2f грн%n", catalog.getAveragePrice());
        System.out.println("removeExpensive(10000): видалено " + catalog.removeExpensive(10000) + ", залишилось " + catalog.size());
        System.out.printf("Нова середня ціна: %.2f грн%n", catalog.getAveragePrice());
    }

    static void task23() {
        header(23, "Реєстр фігур");
        HashMap<String, Shape> canvas = new HashMap<>();
        for (Shape s : List.of(new Circle("C-1", 1.5), new Circle("C-2", 3), new Rectangle("R-1", 2, 3), new Rectangle("R-2", 5, 4))) {
            canvas.put(s.getId(), s);
        }
        System.out.println("Фігура C-1: " + canvas.get("C-1"));
        double total = 0;
        for (Shape s : canvas.values()) {
            total += s.getArea();
        }
        System.out.printf("Сумарна площа: %.2f%n", total);
        Iterator<Shape> it = canvas.values().iterator();
        while (it.hasNext()) {
            Shape s = it.next();
            if (s.getArea() < 15.0) {
                System.out.println("  Видалено (площа < 15): " + s);
                it.remove();
            }
        }
        System.out.println("Залишилось фігур: " + canvas.size());
    }

    static void task24() {
        header(24, "Обробники команд без if-else");
        HashMap<String, Command> commands = new HashMap<>();
        commands.put("/help", new HelpCommand());
        commands.put("/status", new StatusCommand());
        commands.put("/version", new VersionCommand());
        for (String name : new String[]{"/help", "/status", "/unknown", "/version"}) {
            System.out.println(name + ":");
            Command cmd = commands.get(name);
            if (cmd != null) {
                cmd.execute();
            } else {
                System.out.println("  Невідома команда");
            }
        }
    }

    // ------------------------------------------------------------------
    // БЛОК 5
    // ------------------------------------------------------------------

    static void addStudentToGroup(HashMap<String, ArrayList<String>> groups, String groupName, String studentName) {
        if (!groups.containsKey(groupName)) {
            groups.put(groupName, new ArrayList<>());
        }
        groups.get(groupName).add(studentName);
    }

    static void task25() {
        header(25, "Групування студентів");
        HashMap<String, ArrayList<String>> groups = new HashMap<>();
        addStudentToGroup(groups, "КН-11", "Анна");
        addStudentToGroup(groups, "КН-12", "Борис");
        addStudentToGroup(groups, "КН-11", "Віра");
        addStudentToGroup(groups, "ІПЗ-11", "Гліб");
        addStudentToGroup(groups, "КН-12", "Дана");
        addStudentToGroup(groups, "ІПЗ-11", "Євген");
        for (Map.Entry<String, ArrayList<String>> e : new java.util.TreeMap<>(groups).entrySet()) {
            System.out.println("  " + e.getKey() + ": " + e.getValue() + " (студентів: " + e.getValue().size() + ")");
        }
    }

    static void registerVisitor(HashMap<String, HashSet<String>> map, String event, String visitor) {
        map.computeIfAbsent(event, k -> new HashSet<>()).add(visitor);
    }

    static void task26() {
        header(26, "Унікальні учасники подій");
        HashMap<String, HashSet<String>> eventVisitors = new HashMap<>();
        for (String v : new String[]{"Анна", "Борис", "Анна", "Віра", "Борис"}) {
            registerVisitor(eventVisitors, "Java Meetup", v);
        }
        for (String v : new String[]{"Борис", "Гліб", "Віра", "Гліб"}) {
            registerVisitor(eventVisitors, "Hackathon", v);
        }
        System.out.println("Java Meetup: " + new java.util.TreeSet<>(eventVisitors.get("Java Meetup")));
        System.out.println("Hackathon:   " + new java.util.TreeSet<>(eventVisitors.get("Hackathon")));
        HashSet<String> common = new HashSet<>(eventVisitors.get("Java Meetup"));
        common.retainAll(eventVisitors.get("Hackathon"));
        System.out.println("Були на обох подіях: " + new java.util.TreeSet<>(common));
    }

    static void task27() {
        header(27, "Словник довжин векторів");
        HashMap<String, Vector2D> vectors = new HashMap<>();
        vectors.put("v1", new Vector2D(3, 4));
        vectors.put("v2", new Vector2D(1, 1));
        vectors.put("v3", new Vector2D(-6, 8));
        vectors.put("v4", new Vector2D(0, 2));
        vectors.put("v5", new Vector2D(5, 12));
        HashMap<String, Double> lengths = new HashMap<>();
        String longest = null;
        for (Map.Entry<String, Vector2D> e : vectors.entrySet()) {
            double len = e.getValue().length();
            lengths.put(e.getKey(), len);
            if (longest == null || len > lengths.get(longest)) {
                longest = e.getKey();
            }
        }
        for (Map.Entry<String, Double> e : new java.util.TreeMap<>(lengths).entrySet()) {
            System.out.printf("  %s %s -> довжина %.3f%n", e.getKey(), vectors.get(e.getKey()), e.getValue());
        }
        System.out.println("Найдовший вектор: " + longest + " " + vectors.get(longest));
    }

    static void task28() {
        header(28, "Аналітика банківських транзакцій");
        List<Transaction> txs = List.of(
                new Transaction("Олена", 5000), new Transaction("Максим", 1200), new Transaction("Олена", -800),
                new Transaction("Ірина", 3000), new Transaction("Максим", -300), new Transaction("Ірина", -1500),
                new Transaction("Олена", 250), new Transaction("Максим", 700));
        HashMap<String, Double> finalBalances = new HashMap<>();
        HashMap<String, Integer> txCounts = new HashMap<>();
        for (Transaction t : txs) {
            finalBalances.put(t.getClient(), finalBalances.getOrDefault(t.getClient(), 0.0) + t.getAmount());
            txCounts.put(t.getClient(), txCounts.getOrDefault(t.getClient(), 0) + 1);
        }
        String richest = null;
        for (Map.Entry<String, Double> e : new java.util.TreeMap<>(finalBalances).entrySet()) {
            System.out.printf("  %-7s операцій: %d, баланс: %.2f грн%n", e.getKey(), txCounts.get(e.getKey()), e.getValue());
            if (richest == null || e.getValue() > finalBalances.get(richest)) {
                richest = e.getKey();
            }
        }
        System.out.println("Найбільший баланс: " + richest);
    }

    static boolean craftItem(HashMap<String, Integer> inv, HashMap<String, Integer> recipe) {
        for (Map.Entry<String, Integer> need : recipe.entrySet()) {
            if (inv.getOrDefault(need.getKey(), 0) < need.getValue()) {
                return false; // інвентар не змінюємо
            }
        }
        for (Map.Entry<String, Integer> need : recipe.entrySet()) {
            inv.put(need.getKey(), inv.get(need.getKey()) - need.getValue());
        }
        Iterator<Map.Entry<String, Integer>> it = inv.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue() == 0) {
                it.remove();
            }
        }
        return true;
    }

    static void task29() {
        header(29, "Інвентар та крафт");
        HashMap<String, Integer> inventory = new HashMap<>();
        inventory.put("Wood", 5);
        inventory.put("Iron", 3);
        inventory.put("Coal", 2);
        HashMap<String, Integer> swordRecipe = new HashMap<>();
        swordRecipe.put("Iron", 2);
        swordRecipe.put("Wood", 1);
        System.out.println("Крафт меча №1: " + craftItem(inventory, swordRecipe) + ", інвентар: " + new java.util.TreeMap<>(inventory));
        System.out.println("Крафт меча №2: " + craftItem(inventory, swordRecipe) + " (не вистачає Iron), інвентар: "
                + new java.util.TreeMap<>(inventory));
    }

    static void runFinalSummary() {
        // 1) індексація об'єктів за ключем + частотний лічильник
        HashMap<String, Product> catalog = new HashMap<>();
        catalog.put("SKU-1", new Product("SKU-1", "Ноутбук", 28000));
        catalog.put("SKU-2", new Product("SKU-2", "Мишка", 600));
        HashMap<String, Integer> sold = new HashMap<>();
        for (String sku : new String[]{"SKU-1", "SKU-2", "SKU-2", "SKU-2"}) {
            sold.put(sku, sold.getOrDefault(sku, 0) + 1);
        }
        System.out.println("  1) Продано: " + new java.util.TreeMap<>(sold) + ", товар SKU-2: " + catalog.get("SKU-2"));
        // 2) обхід entrySet() та безпечне видалення
        Iterator<Map.Entry<String, Integer>> it = sold.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue() < 2) {
                it.remove();
            }
        }
        System.out.println("  2) Після видалення позицій з продажами < 2: " + sold);
        // 3) захисна копія
        ConfigManager cfg = new ConfigManager();
        cfg.setParam("mode", "prod");
        cfg.getAllParamsCopy().clear();
        System.out.println("  3) Після clear() копії у конфігурації " + cfg.size() + " параметр");
        // 4) поліморфізм у HashMap
        HashMap<String, Shape> shapes = new HashMap<>();
        shapes.put("C", new Circle("C", 1));
        shapes.put("R", new Rectangle("R", 2, 3));
        double area = 0;
        for (Shape s : shapes.values()) {
            area += s.getArea();
        }
        System.out.printf("  4) Сумарна площа фігур: %.2f%n", area);
    }

    static void task30() {
        header(30, "Фінальний підсумок практики та Push у GitHub");
        runFinalSummary();
        System.out.println("Перед здачею: Build -> Rebuild Project, потім у терміналі:");
        System.out.println("  git status");
        System.out.println("  git add src/semester1/practice13/");
        System.out.println("  git commit -m \"feat(practice13): complete 30 HashMap and OOP tasks\"");
        System.out.println("  git push");
    }
}
