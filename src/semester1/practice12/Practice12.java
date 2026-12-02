package semester1.practice12;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import java.util.TreeSet;

/**
 * Практична робота №12: множини (Set), ітератори (Iterator / Iterable)
 * та повторення ООП. Класи для завдань лежать у файлах Block*.java цього пакета.
 */
public class Practice12 {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        // Блок 1: основи множин
        task1(); task2(); task3(); task4(); task5(); task6(); task7(); task8();
        // Блок 2: теорія множин та equals/hashCode
        task9(); task10(); task11(); task12(); task13(); task14(); task15(); task16();
        // Блок 3: Iterator, ListIterator, ConcurrentModificationException
        task17(); task18(); task19(); task20(); task21(); task22(); task23(); task24();
        // Блок 4: власний Iterable та повторення ООП
        task25(); task26(); task27(); task28(); task29(); task30(); task31(); task32();
        // Блок 5: комплексна синергія
        task33(); task34(); task35(); task36(); task37(); task38(); task39(); task40();
    }

    private static void header(int n, String title) {
        System.out.println("\n=== Завдання " + n + ": " + title + " ===");
    }

    // ------------------------------------------------------------------
    // БЛОК 1
    // ------------------------------------------------------------------

    static void task1() {
        header(1, "HashSet Basics");
        Set<String> langs = new HashSet<>();
        for (String l : new String[]{"Java", "Python", "C++", "Java", "Kotlin", "Python"}) {
            System.out.println("  add(\"" + l + "\") -> " + langs.add(l));
        }
        System.out.println("Розмір: " + langs.size());
        System.out.println("contains(Java): " + langs.contains("Java") + ", contains(Rust): " + langs.contains("Rust"));
        langs.remove("C++");
        System.out.println("Після remove(C++): " + langs);
    }

    static void task2() {
        header(2, "HashSet vs LinkedHashSet vs TreeSet");
        String[] cities = {"Львів", "Київ", "Одеса", "Дніпро", "Харків", "Київ", "Львів", "Чернівці"};
        Set<String> hash = new HashSet<>(Arrays.asList(cities));
        Set<String> linked = new LinkedHashSet<>(Arrays.asList(cities));
        Set<String> tree = new TreeSet<>(Arrays.asList(cities));
        System.out.println("HashSet:       " + hash);
        System.out.println("LinkedHashSet: " + linked);
        System.out.println("TreeSet:       " + tree);
        // HashSet: порядок залежить від хешів, його не можна передбачити.
        // LinkedHashSet: порядок першої появи елементів (Львів, Київ, Одеса, ...).
        // TreeSet: алфавітний порядок (природний порядок рядків).
    }

    static List<String> deduplicatePreserveOrder(List<String> input) {
        return new ArrayList<>(new LinkedHashSet<>(input));
    }

    static void task3() {
        header(3, "Дедуплікація зі збереженням порядку");
        List<String> rawLogs = List.of("192.168.1.10", "10.0.0.5", "192.168.1.10", "172.16.0.1", "10.0.0.5",
                "192.168.1.77", "192.168.1.10", "8.8.8.8", "172.16.0.1", "1.1.1.1", "8.8.4.4", "8.8.8.8");
        List<String> unique = deduplicatePreserveOrder(rawLogs);
        System.out.println("До: " + rawLogs.size() + ", після: " + unique.size()
                + ", відкинуто дублікатів: " + (rawLogs.size() - unique.size()));
        System.out.println(unique);
    }

    static String findFirstDuplicate(List<String> ids) {
        Set<String> seen = new HashSet<>();
        for (String id : ids) {
            if (!seen.add(id)) { // add() повернув false: елемент уже був
                return id;
            }
        }
        return null;
    }

    static void task4() {
        header(4, "Перший повторюваний чек");
        System.out.println("Зі дублікатом: " + findFirstDuplicate(List.of("R-1", "R-2", "R-3", "R-2", "R-1")));
        System.out.println("Унікальний список: " + findFirstDuplicate(List.of("R-1", "R-2", "R-3")));
    }

    static void task5() {
        header(5, "Унікальні слова у тексті (TreeSet)");
        String text = "Java is fast, Java is safe! Collections: List, Set, and Iterator.";
        String[] words = text.replaceAll("\\p{Punct}", "").toLowerCase().split("\\s+");
        TreeSet<String> unique = new TreeSet<>(Arrays.asList(words));
        System.out.println("Усього слів: " + words.length + ", унікальних: " + unique.size());
        System.out.println("Перше за алфавітом: " + unique.first() + ", останнє: " + unique.last());
        System.out.printf("Лексичне різноманіття: %.2f%%%n", 100.0 * unique.size() / words.length);
        System.out.println("Слова: " + unique);
    }

    static boolean registerPromoCode(Set<String> activeCodes, String code) {
        if (code == null || code.isBlank()) {
            return false;
        }
        return activeCodes.add(code.trim().toUpperCase());
    }

    static void task6() {
        header(6, "Промокоди та null");
        Set<String> hash = new HashSet<>();
        Set<String> linked = new LinkedHashSet<>();
        hash.add(null);
        hash.add(null);
        linked.add(null);
        linked.add(null);
        System.out.println("HashSet з null: size=" + hash.size() + ", LinkedHashSet з null: size=" + linked.size());
        try {
            new TreeSet<String>().add(null);
        } catch (NullPointerException e) {
            System.out.println("TreeSet.add(null) -> NullPointerException (потрібне порівняння елементів)");
        }
        Set<String> codes = new HashSet<>();
        System.out.println("registerPromoCode(\"sale10\"): " + registerPromoCode(codes, "sale10"));
        System.out.println("registerPromoCode(\"SALE10\"): " + registerPromoCode(codes, "SALE10") + " (дублікат)");
        System.out.println("registerPromoCode(null):      " + registerPromoCode(codes, null));
        System.out.println("registerPromoCode(\"  \"):      " + registerPromoCode(codes, "  "));
        System.out.println("Активні коди: " + codes);
    }

    static void task7() {
        header(7, "Діапазони температур (NavigableSet)");
        TreeSet<Double> t = new TreeSet<>(List.of(-4.5, 0.0, 12.3, 18.7, 22.1, 25.0, 31.4, 36.6, 40.2, 15.5));
        System.out.println("Мінімум: " + t.first() + ", максимум: " + t.last());
        System.out.println("Нижче 20: " + t.headSet(20.0));
        System.out.println("Від 25 і вище: " + t.tailSet(25.0));
        System.out.println("Комфортний діапазон [15; 32): " + t.subSet(15.0, 32.0));
        System.out.println("Найближчі до 20.0: floor = " + t.floor(20.0) + ", ceiling = " + t.ceiling(20.0));
    }

    static void task8() {
        header(8, "Бенчмарк contains(): ArrayList проти HashSet");
        List<Integer> arrayList = new ArrayList<>();
        Set<Integer> hashSet = new HashSet<>();
        for (int i = 0; i < 100_000; i++) {
            arrayList.add(i);
            hashSet.add(i);
        }
        int found = 0;
        long start = System.nanoTime();
        for (int q = 90_000; q < 100_000; q++) {
            if (arrayList.contains(q)) {
                found++;
            }
        }
        long listNs = System.nanoTime() - start;

        start = System.nanoTime();
        for (int q = 90_000; q < 100_000; q++) {
            if (hashSet.contains(q)) {
                found++;
            }
        }
        long setNs = System.nanoTime() - start;
        System.out.printf("ArrayList: %.2f мс (O(n)), HashSet: %.2f мс (O(1)), знайдено %d%n",
                listNs / 1e6, setNs / 1e6, found);
        System.out.printf("HashSet швидший приблизно у %.0f раз%n", (double) listNs / Math.max(1, setNs));
    }

    // ------------------------------------------------------------------
    // БЛОК 2
    // ------------------------------------------------------------------

    static void task9() {
        header(9, "SetMathUtils");
        Set<Integer> a = new LinkedHashSet<>(List.of(1, 2, 3, 4, 5));
        Set<Integer> b = new LinkedHashSet<>(List.of(4, 5, 6, 7, 8));
        System.out.println("A U B   = " + SetMathUtils.union(a, b));
        System.out.println("A n B   = " + SetMathUtils.intersection(a, b));
        System.out.println("A \\ B   = " + SetMathUtils.difference(a, b));
        System.out.println("A (+) B = " + SetMathUtils.symmetricDifference(a, b));
        System.out.println("Вихідні множини не змінились: A=" + a + ", B=" + b);
    }

    static double jaccard(Set<String> a, Set<String> b) {
        if (a.isEmpty() && b.isEmpty()) {
            return 1.0;
        }
        return (double) SetMathUtils.intersection(a, b).size() / SetMathUtils.union(a, b).size();
    }

    static void task10() {
        header(10, "Індекс Жаккара");
        Set<String> vacancy = new LinkedHashSet<>(List.of("Java", "SQL", "Git", "Docker", "Spring"));
        String[] names = {"Анна", "Богдан", "Олена"};
        List<Set<String>> candidates = List.of(
                new LinkedHashSet<>(List.of("Java", "SQL", "Git")),
                new LinkedHashSet<>(List.of("Java", "Python", "Docker", "Git")),
                new LinkedHashSet<>(List.of("Java", "SQL", "Git", "Docker", "Spring", "Python")));
        for (int i = 0; i < names.length; i++) {
            System.out.printf("%-7s J = %.2f%%, не вистачає: %s%n", names[i],
                    100 * jaccard(candidates.get(i), vacancy), SetMathUtils.difference(vacancy, candidates.get(i)));
        }
    }

    static boolean hasAccess(Set<String> userPerms, Set<String> requiredPerms) {
        return userPerms.containsAll(requiredPerms);
    }

    static Set<String> getMissingPermissions(Set<String> userPerms, Set<String> requiredPerms) {
        return SetMathUtils.difference(requiredPerms, userPerms);
    }

    static void task11() {
        header(11, "Права доступу через containsAll");
        Set<String> user = Set.of("READ", "WRITE", "EXPORT");
        Set<String> full = Set.of("READ", "EXPORT");
        Set<String> partial = Set.of("READ", "DELETE", "ADMIN");
        Set<String> none = Set.of();
        System.out.println("Повний доступ:   " + hasAccess(user, full) + ", бракує " + getMissingPermissions(user, full));
        System.out.println("Часткова нестача: " + hasAccess(user, partial) + ", бракує "
                + new TreeSet<>(getMissingPermissions(user, partial)));
        System.out.println("Порожні вимоги:  " + hasAccess(user, none) + ", бракує " + getMissingPermissions(user, none));
    }

    static void task12() {
        header(12, "equals / hashCode");
        Set<BrokenPoint2D> broken = new HashSet<>();
        Set<ValidPoint2D> valid = new HashSet<>();
        int[][] pts = {{0, 0}, {3, 4}, {0, 0}, {3, 4}};
        for (int[] p : pts) {
            broken.add(new BrokenPoint2D(p[0], p[1]));
            valid.add(new ValidPoint2D(p[0], p[1]));
        }
        System.out.println("BrokenPoint2D (без equals/hashCode): size = " + broken.size());
        System.out.println("ValidPoint2D  (з equals/hashCode):   size = " + valid.size());
        System.out.println("valid.contains(new ValidPoint2D(3, 4)) = " + valid.contains(new ValidPoint2D(3, 4)));
    }

    static void task13() {
        header(13, "Реєстр студентів");
        Set<StudentRecord> registry = new HashSet<>();
        StudentRecord[] records = {
                new StudentRecord("ST-101", "Олена Бойко", 91.5),
                new StudentRecord("ST-102", "Максим Лис", 78.0),
                new StudentRecord("ST-103", "Іра Мазур", 85.2),
                new StudentRecord("ST-101", "Олена Бойко", 55.0), // той самий ключ, інший gpa
                new StudentRecord("ST-104", "Тарас Кім", 67.9)};
        for (StudentRecord r : records) {
            System.out.println("  add(" + r + ") -> " + registry.add(r));
        }
        System.out.println("Розмір реєстру: " + registry.size() + " (дублікат ST-101 відхилено)");
    }

    static void task14() {
        header(14, "Пастка змінюваного ключа");
        Set<MutableTag> set = new HashSet<>();
        MutableTag t = new MutableTag("java");
        set.add(t);
        System.out.println("До зміни: contains = " + set.contains(t));
        t.setLabel("kotlin");
        System.out.println("Після setLabel: contains = " + set.contains(t) + ", remove = " + set.remove(t)
                + ", size = " + set.size() + "  <- об'єкт «загубився» у хеш-таблиці!");

        Set<MutableTag> safe = new HashSet<>();
        MutableTag s = new MutableTag("java");
        safe.add(s);
        safe.remove(s);          // 1) спочатку видаляємо
        s.setLabel("kotlin");    // 2) змінюємо
        safe.add(s);             // 3) додаємо знову
        System.out.println("Безпечне оновлення (remove -> зміна -> add): contains = " + safe.contains(s));
    }

    static void task15() {
        header(15, "TreeSet: Comparable та Comparator");
        List<ServerNode> nodes = List.of(
                new ServerNode("srv-alpha", 25, 70), new ServerNode("srv-beta", 25, 30),
                new ServerNode("srv-gamma", 12, 90), new ServerNode("srv-delta", 40, 55));
        TreeSet<ServerNode> byPing = new TreeSet<>(nodes);
        TreeSet<ServerNode> byLoad = new TreeSet<>(
                java.util.Comparator.comparingDouble(ServerNode::getCpuLoad).reversed()
                        .thenComparing(ServerNode::getHostName));
        byLoad.addAll(nodes);
        System.out.println("За зростанням пінгу (Comparable):");
        byPing.forEach(n -> System.out.println("  " + n));
        System.out.println("За спаданням навантаження CPU (Comparator):");
        byLoad.forEach(n -> System.out.println("  " + n));
    }

    static void task16() {
        header(16, "Перпендикулярні вектори");
        int[][] raw = {{1, 0}, {0, 1}, {1, 0}, {2, 0}, {0, 3}, {1, 1}, {-1, 1}, {0, 0}, {0, 1}};
        Set<IntVector2D> set = new LinkedHashSet<>();
        for (int[] r : raw) {
            set.add(new IntVector2D(r[0], r[1]));
        }
        System.out.println("Унікальних векторів: " + set.size() + " з " + raw.length + " " + set);
        List<IntVector2D> list = new ArrayList<>(set);
        System.out.println("Перпендикулярні пари:");
        for (int i = 0; i < list.size(); i++) {
            for (int j = i + 1; j < list.size(); j++) {
                IntVector2D u = list.get(i);
                IntVector2D v = list.get(j);
                if (!u.isZero() && !v.isZero() && u.dotProduct(v) == 0) {
                    System.out.println("  " + u + " _|_ " + v);
                }
            }
        }
    }

    // ------------------------------------------------------------------
    // БЛОК 3
    // ------------------------------------------------------------------

    static <T> void printViaIterator(Iterable<T> collection, String title) {
        System.out.println(title + ":");
        Iterator<T> it = collection.iterator();
        int n = 1;
        while (it.hasNext()) {
            System.out.println("  " + (n++) + ". " + it.next());
        }
    }

    static void task17() {
        header(17, "Обхід через Iterator");
        List<String> planets = List.of("Меркурій", "Венера", "Земля", "Марс");
        printViaIterator(new ArrayList<>(planets), "ArrayList");
        printViaIterator(new HashSet<>(planets), "HashSet");
        printViaIterator(new LinkedHashSet<>(planets), "LinkedHashSet");
        printViaIterator(new TreeSet<>(planets), "TreeSet");
    }

    static void task18() {
        header(18, "ConcurrentModificationException");
        List<Integer> numbers = new ArrayList<>(List.of(10, 15, 22, 33, 40, 55, 60));
        try {
            for (Integer n : numbers) {
                if (n % 2 != 0) {
                    numbers.remove(n); // змінюємо список під час for-each
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("Перехоплено CME: for-each використовує прихований Iterator, "
                    + "а remove() списку змінив modCount повз нього");
        }
        List<Integer> fresh = new ArrayList<>(List.of(10, 15, 22, 33, 40, 55, 60));
        Iterator<Integer> it = fresh.iterator();
        while (it.hasNext()) {
            if (it.next() % 2 != 0) {
                it.remove();
            }
        }
        System.out.println("Через Iterator.remove(): " + fresh);
    }

    static int purgeExpiredSessions(Set<UserSession> sessions, int maxIdleMinutes) {
        int removed = 0;
        Iterator<UserSession> it = sessions.iterator();
        while (it.hasNext()) {
            if (it.next().getIdleMinutes() > maxIdleMinutes) {
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    static void task19() {
        header(19, "Очищення сесій через Iterator.remove()");
        Set<UserSession> sessions = new LinkedHashSet<>();
        int[] idle = {2, 15, 45, 120, 8, 61, 30};
        for (int i = 0; i < idle.length; i++) {
            sessions.add(new UserSession("tok-" + (i + 1), idle[i]));
        }
        System.out.println("До очищення: " + sessions.size() + " сесій");
        int removed = purgeExpiredSessions(sessions, 30);
        System.out.println("Видалено прострочених (> 30 хв): " + removed);
        System.out.println("Залишилось: " + sessions);
    }

    static void task20() {
        header(20, "ListIterator: вперед і назад");
        List<String> stations = new ArrayList<>(List.of("Вокзальна", "Університет", "Театральна", "Хрещатик", "Арсенальна"));
        ListIterator<String> lit = stations.listIterator();
        System.out.println("Прямий маршрут:");
        while (lit.hasNext()) {
            int idx = lit.nextIndex();
            System.out.println("  " + idx + ": " + lit.next());
        }
        System.out.println("Зворотний маршрут:");
        while (lit.hasPrevious()) {
            int idx = lit.previousIndex();
            System.out.println("  " + idx + ": " + lit.previous());
        }
    }

    static void task21() {
        header(21, "ListIterator.set() та add()");
        List<String> commands = new ArrayList<>(List.of("START", "LOAD", "ERROR_TEMP", "PROCESS", "STOP"));
        ListIterator<String> lit = commands.listIterator();
        while (lit.hasNext()) {
            String cmd = lit.next();
            if (cmd.equals("ERROR_TEMP")) {
                lit.set("RETRY");
            } else if (cmd.equals("LOAD")) {
                lit.add("VALIDATE"); // вставляється одразу після LOAD
            }
        }
        System.out.println(commands + " (очікується [START, LOAD, VALIDATE, RETRY, PROCESS, STOP])");
    }

    static int cleanWithIterator(List<Double> data) {
        int removed = 0;
        Iterator<Double> it = data.iterator();
        while (it.hasNext()) {
            Double v = it.next();
            if (v == null || Double.isNaN(v) || v < 0 || v > 100.0) {
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    static int cleanWithRemoveIf(List<Double> data) {
        int before = data.size();
        data.removeIf(v -> v == null || Double.isNaN(v) || v < 0 || v > 100.0);
        return before - data.size();
    }

    static void task22() {
        header(22, "removeIf() проти Iterator");
        List<Double> readings = List.of(21.5, Double.NaN, 36.6, -5.0, 99.9, 150.0, 42.0, 0.0, 77.7, 101.0, 18.3, 55.5);
        List<Double> a = new ArrayList<>(readings);
        List<Double> b = new ArrayList<>(readings);
        int removedA = cleanWithIterator(a);
        int removedB = cleanWithRemoveIf(b);
        System.out.println("Iterator: видалено " + removedA + " -> " + a);
        System.out.println("removeIf: видалено " + removedB + " -> " + b);
        System.out.println("Результати однакові: " + a.equals(b));
        System.out.printf("Середнє валідних: %.2f%n", a.stream().mapToDouble(Double::doubleValue).average().orElse(0));
    }

    static int removeDuplicatesInPlace(List<String> list) {
        Set<String> seen = new HashSet<>();
        int removed = 0;
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (!seen.add(it.next())) {
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    static void task23() {
        header(23, "Дублікати на місці: Iterator + HashSet");
        List<String> tags = new ArrayList<>(List.of("oop", "java", "set", "java", "iterator", "oop", "list", "set"));
        System.out.println("До:    " + tags);
        int removed = removeDuplicatesInPlace(tags);
        System.out.println("Після: " + tags + " (видалено " + removed + ", перша поява збережена)");
    }

    static List<Integer> mergeSortedUnique(List<Integer> a, List<Integer> b) {
        List<Integer> result = new ArrayList<>();
        Iterator<Integer> ia = a.iterator();
        Iterator<Integer> ib = b.iterator();
        Integer x = ia.hasNext() ? ia.next() : null;
        Integer y = ib.hasNext() ? ib.next() : null;
        while (x != null || y != null) {
            Integer smallest;
            if (y == null || (x != null && x < y)) {
                smallest = x;
                x = ia.hasNext() ? ia.next() : null;
            } else if (x == null || y < x) {
                smallest = y;
                y = ib.hasNext() ? ib.next() : null;
            } else { // x == y: беремо одне значення і зсуваємо обидва ітератори
                smallest = x;
                x = ia.hasNext() ? ia.next() : null;
                y = ib.hasNext() ? ib.next() : null;
            }
            if (result.isEmpty() || !result.get(result.size() - 1).equals(smallest)) {
                result.add(smallest);
            }
        }
        return result;
    }

    static void task24() {
        header(24, "Злиття двох відсортованих списків");
        List<Integer> a = List.of(1, 4, 7, 12, 20);
        List<Integer> b = List.of(2, 4, 9, 12, 15, 25);
        System.out.println(mergeSortedUnique(a, b) + " (очікується [1, 2, 4, 7, 9, 12, 15, 20, 25])");
    }

    // ------------------------------------------------------------------
    // БЛОК 4
    // ------------------------------------------------------------------

    static void task25() {
        header(25, "ArithmeticProgression implements Iterable");
        ArithmeticProgression ap = new ArithmeticProgression(3, 2.5, 10);
        double sum = 0;
        for (double v : ap) {
            sum += v;
        }
        System.out.printf("Сума обходом: %.2f, за формулою S_n: %.2f%n", sum, ap.analyticSum());
    }

    static void task26() {
        header(26, "Playlist implements Iterable<Song>");
        Playlist pl = new Playlist();
        pl.addTrack(new Song("Believer", "Imagine Dragons", 204));
        pl.addTrack(new Song("Stay", "Kid LAROI", 141));
        pl.addTrack(new Song("Believer", "Imagine Dragons", 204)); // дублікат, відхилено
        pl.addTrack(new Song("Zaz", "Je veux", 183));
        int total = 0;
        for (Song s : pl) {
            total += s.getDurationSec();
        }
        System.out.println("Унікальних треків: " + pl.size() + ", загальна тривалість: " + total + " с");
        try {
            Iterator<Song> it = pl.iterator();
            it.next();
            it.remove();
        } catch (UnsupportedOperationException e) {
            System.out.println("it.remove() заборонено: плейлист захищений від зовнішніх змін");
        }
        pl.getTracksCopy().clear();
        System.out.println("Після clear() копії у плейлисті все ще " + pl.size() + " треки");
    }

    static void task27() {
        header(27, "Поліморфні фігури + Iterator + instanceof");
        List<AbstractShape> shapes = new ArrayList<>(List.of(
                new Circle("Коло-1", 1), new Circle("Коло-2", 3),
                new Rectangle("Прямокутник-1", 2, 3), new Rectangle("Прямокутник-2", 5, 4),
                new FixedStampSquare("Штамп-1", 4), new FixedStampSquare("Штамп-2", 3)));
        Iterator<AbstractShape> it = shapes.iterator();
        while (it.hasNext()) {
            if (it.next().area() < 15.0) {
                it.remove();
            }
        }
        System.out.println("Після видалення фігур з площею < 15:");
        for (AbstractShape s : shapes) {
            if (s instanceof Scalable sc) {
                sc.scale(1.5);
            }
            System.out.println("  " + s + (s instanceof Scalable ? "  [збільшено у 1.5 раза]" : "  [не масштабується]"));
        }
    }

    static void task28() {
        header(28, "Портфель активів: Set + final + Iterator");
        Set<FinancialAsset> portfolio = new LinkedHashSet<>();
        System.out.println("  NVDA: " + portfolio.add(new TechStock("NVDA", 50_000, 18.0, 0.5)));
        System.out.println("  OVDP: " + portfolio.add(new GovernmentBond("OVDP-27", 100_000, 15.5)));
        System.out.println("  DEP:  " + portfolio.add(new GovernmentBond("DEP-1", 30_000, 3.5)));
        System.out.println("  NVDA (дублікат): " + portfolio.add(new TechStock("NVDA", 10_000, 5.0, 0.0)));
        Iterator<FinancialAsset> it = portfolio.iterator();
        while (it.hasNext()) {
            FinancialAsset a = it.next();
            if (a.annualYieldPercent() < 5.0) {
                System.out.println("  Видалено (дохідність < 5%): " + a);
                it.remove();
            }
        }
        double profit = 0;
        for (FinancialAsset a : portfolio) {
            profit += a.calculateAnnualProfit();
        }
        System.out.printf("Активів у портфелі: %d, річний прибуток: %.2f грн%n", portfolio.size(), profit);
    }

    static void task29() {
        header(29, "PrimeNumberGenerator");
        Set<Integer> primes = new TreeSet<>();
        StringBuilder sb = new StringBuilder();
        for (int p : new PrimeNumberGenerator(100)) {
            primes.add(p);
            sb.append(p).append(' ');
        }
        System.out.println("Прості числа до 100: " + sb.toString().trim());
        boolean found = false;
        for (int p : primes) {
            if (primes.contains(84 - p)) {
                System.out.println("Гольдбах для 84: 84 = " + p + " + " + (84 - p));
                found = true;
                break;
            }
        }
        System.out.println("Гіпотеза Гольдбаха для 84 підтверджена: " + found);
    }

    static void task30() {
        header(30, "FilteredIterator<T>");
        List<StudentRecord> students = List.of(
                new StudentRecord("ST-1", "Анна", 95.0), new StudentRecord("ST-2", "Борис", 72.5),
                new StudentRecord("ST-3", "Віра", 90.0), new StudentRecord("ST-4", "Гліб", 88.0));
        Iterator<StudentRecord> top = new FilteredIterator<>(students.iterator(), s -> s.getGpa() >= 90);
        System.out.println("Студенти з gpa >= 90:");
        while (top.hasNext()) {
            System.out.println("  " + top.next());
        }
        Set<Integer> numbers = new TreeSet<>(List.of(3, 7, 10, 14, 20, 21, 28, 35, 40));
        Iterator<Integer> sevens = new FilteredIterator<>(numbers.iterator(), n -> n % 7 == 0);
        StringBuilder sb = new StringBuilder("Кратні 7:");
        while (sevens.hasNext()) {
            sb.append(' ').append(sevens.next());
        }
        System.out.println(sb);
    }

    static void task31() {
        header(31, "Бібліотечний каталог");
        List<Book> raw = List.of(
                new Book("978-1", "Clean Code", 2008), new Book("978-2", "Effective Java", 2018),
                new Book("978-1", "Clean Code (2-ге видання)", 2008), new Book("978-3", "Java Concurrency", 2006),
                new Book("978-4", "Java 21 in Action", 2023));
        Set<Book> unique = new HashSet<>(raw);
        System.out.println("Записів: " + raw.size() + ", унікальних за ISBN: " + unique.size());
        TreeSet<Book> sorted = new TreeSet<>(Book.BY_YEAR_DESC_THEN_TITLE);
        sorted.addAll(unique);
        Iterator<Book> it = sorted.iterator();
        while (it.hasNext()) {
            if (it.next().getYear() < 2015) {
                it.remove();
            }
        }
        System.out.println("Книги після 2015 (нові спочатку):");
        sorted.forEach(b -> System.out.println("  " + b));
    }

    static void task32() {
        header(32, "SmartHomeHub");
        SmartHomeHub hub = new SmartHomeHub();
        hub.addSensor(new TempSensor("T-1", true));
        hub.addSensor(new MotionSensor("M-1", false));
        hub.addSensor(new SmokeSensor("S-1", true));
        hub.addSensor(new MotionSensor("M-2", true));
        hub.addSensor(new TempSensor("T-1", true)); // дублікат за sensorId
        System.out.println("Датчиків у хабі: " + hub.size());
        System.out.println("Видалено офлайн-датчиків: " + hub.removeOfflineSensors());
        System.out.println("Калібрування підтримуваних датчиків:");
        hub.calibrateAllSupported();
        for (AbstractSensor s : hub) {
            System.out.println("  " + s);
        }
    }

    // ------------------------------------------------------------------
    // БЛОК 5
    // ------------------------------------------------------------------

    static Set<String> mutualFriends(Set<String> u1, Set<String> u2) {
        return SetMathUtils.intersection(u1, u2);
    }

    static Set<String> suggestedFriends(String user, Set<String> myFriends, Set<String> friendOfFriendSet) {
        Set<String> result = SetMathUtils.difference(friendOfFriendSet, myFriends);
        result.remove(user);
        return result;
    }

    static int uniqueNetworkSize(List<Set<String>> allGroups) {
        Set<String> all = new HashSet<>();
        for (Set<String> g : allGroups) {
            all.addAll(g);
        }
        return all.size();
    }

    static void task33() {
        header(33, "Соціальна мережа: спільні друзі та рекомендації");
        Set<String> alex = new LinkedHashSet<>(List.of("Maria", "Bohdan", "Dmytro"));
        Set<String> maria = new LinkedHashSet<>(List.of("Alex", "Bohdan", "Olena", "Sofia"));
        Set<String> bohdan = new LinkedHashSet<>(List.of("Alex", "Maria", "Olena"));
        Set<String> olena = new LinkedHashSet<>(List.of("Maria", "Bohdan", "Taras"));
        System.out.println("Спільні друзі Alex і Maria: " + mutualFriends(alex, maria));
        Set<String> friendsOfFriends = new LinkedHashSet<>();
        friendsOfFriends.addAll(maria);
        friendsOfFriends.addAll(bohdan);
        System.out.println("Можливо, ви знаєте (для Alex): " + suggestedFriends("Alex", alex, friendsOfFriends));
        System.out.println("Унікальних людей у мережі: " + uniqueNetworkSize(List.of(alex, maria, bohdan, olena)));
    }

    static void task34() {
        header(34, "Матриця: унікальні значення та нулі");
        int[][] matrix = {
                {1, 0, 3, 4, 5},
                {2, 3, 0, 5, 6},
                {7, 8, 9, 0, 1},
                {5, 0, 3, 8, 1}};
        TreeSet<Integer> all = new TreeSet<>();
        Set<Integer> firstRow = new HashSet<>();
        Set<Integer> lastRow = new HashSet<>();
        List<String> zeros = new ArrayList<>();
        for (int r = 0; r < matrix.length; r++) {
            for (int c = 0; c < matrix[r].length; c++) {
                all.add(matrix[r][c]);
                if (r == 0) {
                    firstRow.add(matrix[r][c]);
                }
                if (r == matrix.length - 1) {
                    lastRow.add(matrix[r][c]);
                }
                if (matrix[r][c] == 0) {
                    zeros.add(r + ":" + c);
                }
            }
        }
        System.out.println("Унікальні елементи: " + all);
        System.out.println("У першому й останньому рядку одночасно: " + new TreeSet<>(SetMathUtils.intersection(firstRow, lastRow)));
        ListIterator<String> lit = zeros.listIterator();
        while (lit.hasNext()) {
            String[] rc = lit.next().split(":");
            lit.set("[row=" + rc[0] + ", col=" + rc[1] + "]");
        }
        System.out.println("Координати нулів: " + zeros);
    }

    static void task35() {
        header(35, "Антиспам-конвеєр");
        Set<String> blacklisted = Set.of("spam-casino.biz", "fake-bank.ru");
        List<EmailMessage> inbox = new ArrayList<>(List.of(
                new EmailMessage("M-1", "company.com", "Звіт за квартал", 0.05),
                new EmailMessage("M-2", "spam-casino.biz", "Ви виграли!", 0.99),
                new EmailMessage("M-3", "uni.edu.ua", "Розклад", 0.10),
                new EmailMessage("M-1", "company.com", "Звіт за квартал (повтор)", 0.05),
                new EmailMessage("M-4", "newsletter.io", "Знижки -90%", 0.85),
                new EmailMessage("M-5", "fake-bank.ru", "Підтвердіть пароль", 0.40),
                new EmailMessage("M-6", "friend.org", "Зустрічаємось?", 0.02)));
        Set<String> seenIds = new HashSet<>();
        int byDuplicate = 0, byDomain = 0, byScore = 0;
        Iterator<EmailMessage> it = inbox.iterator();
        while (it.hasNext()) {
            EmailMessage m = it.next();
            if (!seenIds.add(m.getId())) {
                byDuplicate++;
                it.remove();
            } else if (blacklisted.contains(m.getSenderDomain())) {
                byDomain++;
                it.remove();
            } else if (m.getSpamScore() >= 0.8) {
                byScore++;
                it.remove();
            }
        }
        System.out.println("Доставлено листів: " + inbox.size());
        inbox.forEach(m -> System.out.println("  " + m));
        System.out.println("Відфільтровано: дублікатів " + byDuplicate + ", чорний список " + byDomain
                + ", високий spamScore " + byScore);
    }

    static List<Interval> mergeIntervals(Set<Interval> sorted) {
        List<Interval> result = new ArrayList<>();
        Iterator<Interval> it = sorted.iterator();
        if (!it.hasNext()) {
            return result;
        }
        Interval first = it.next();
        double start = first.getStart();
        double end = first.getEnd();
        while (it.hasNext()) {
            Interval next = it.next();
            if (next.getStart() <= end) {
                end = Math.max(end, next.getEnd());
            } else {
                result.add(new Interval(start, end));
                start = next.getStart();
                end = next.getEnd();
            }
        }
        result.add(new Interval(start, end));
        return result;
    }

    static void task36() {
        header(36, "Об'єднання інтервалів");
        TreeSet<Interval> set = new TreeSet<>(List.of(new Interval(1, 4), new Interval(2, 6), new Interval(8, 10),
                new Interval(9, 12), new Interval(3, 5), new Interval(10, 11)));
        set.add(new Interval(1, 4)); // сьомий, дублікат
        System.out.println("Вхідні (унікальні) інтервали: " + set);
        List<Interval> merged = mergeIntervals(set);
        double total = 0;
        for (Interval i : merged) {
            total += i.length();
        }
        System.out.println("Злиті: " + merged + ", сумарна довжина: " + total);
    }

    static void task37() {
        header(37, "Диспетчер авіарейсів");
        Set<AbstractFlight> schedule = new LinkedHashSet<>(List.of(
                new DomesticFlight("PS-101", 20),
                new InternationalCharterFlight("OK-777", 200, "Чехія"),
                new InternationalCharterFlight("LH-412", 45, "Німеччина"),
                new DomesticFlight("PS-202", 190),
                new InternationalCharterFlight("PC-55", 10, "Туреччина"),
                new InternationalCharterFlight("LO-901", 90, "Німеччина")));
        Iterator<AbstractFlight> it = schedule.iterator();
        while (it.hasNext()) {
            AbstractFlight f = it.next();
            if (f.getDelayMinutes() > 180) {
                System.out.println("  Скасовано: " + f);
                it.remove();
            }
        }
        TreeSet<String> countries = new TreeSet<>();
        for (AbstractFlight f : schedule) {
            if (f instanceof InternationalFlight intl) {
                countries.add(intl.getDestinationCountry());
            }
        }
        System.out.println("Активних рейсів: " + schedule.size() + ", країни призначення: " + countries);
    }

    static void task38() {
        header(38, "Крипто-арбітраж та аномальні ордери");
        Set<String> binance = new LinkedHashSet<>(List.of("BTC/USDT", "ETH/USDT", "SOL/USDT", "BNB/USDT"));
        Set<String> kraken = new LinkedHashSet<>(List.of("BTC/USDT", "ETH/USDT", "XRP/USDT", "ADA/USDT"));
        Set<String> arbitrage = SetMathUtils.intersection(binance, kraken);
        System.out.println("Спільні пари (арбітраж): " + arbitrage);
        System.out.println("Ексклюзивні пари (A (+) B): " + SetMathUtils.symmetricDifference(binance, kraken));
        List<TradeOrder> orders = new ArrayList<>(List.of(
                new TradeOrder("O-1", "BTC/USDT", 65_000, 0.5),
                new TradeOrder("O-2", "SOL/USDT", 150, 10),
                new TradeOrder("O-3", "ETH/USDT", 3_200, 2),
                new TradeOrder("O-4", "ETH/USDT", 3_150, 0),
                new TradeOrder("O-5", "BTC/USDT", 64_800, 0.25),
                new TradeOrder("O-6", "XRP/USDT", 0.6, 1000)));
        Iterator<TradeOrder> it = orders.iterator();
        while (it.hasNext()) {
            TradeOrder o = it.next();
            if (!arbitrage.contains(o.getPair()) || o.getVolume() <= 0) {
                System.out.println("  Видалено ордер: " + o);
                it.remove();
            }
        }
        double liquidity = 0;
        for (TradeOrder o : orders) {
            liquidity += o.getPrice() * o.getVolume();
        }
        System.out.printf("Ордерів залишилось: %d, сумарна ліквідність: %.2f USDT%n", orders.size(), liquidity);
    }

    static void task39() {
        header(39, "Гільдія RPG: бафи, отрута, регенерація");
        List<RpgHero> party = new ArrayList<>(List.of(
                new Warrior("Конан", 100), new Mage("Мерлін", 30, true), new Ranger("Робін", 40, true)));
        for (int turn = 1; turn <= 3; turn++) {
            System.out.println("-- Хід " + turn + " --");
            Iterator<RpgHero> it = party.iterator();
            while (it.hasNext()) {
                RpgHero h = it.next();
                boolean applied = h.applyBuff("HASTE");
                System.out.println("  " + h.getName() + ": баф HASTE " + (applied ? "накладено" : "уже діє, повторно не накладається"));
                if (h instanceof Poisonable p && p.isPoisoned()) {
                    p.tickPoison();
                }
                if (h instanceof Regenerating r) {
                    r.healTurn();
                }
                System.out.println("    HP: " + h.getHp());
                if (h.getHp() <= 0) {
                    System.out.println("    " + h.getName() + " вибуває з бою!");
                    it.remove();
                }
            }
        }
        System.out.println("У загоні залишилось героїв: " + party.size());
    }

    static void runFinalSummary() {
        // 1) List -> Set з власними equals/hashCode
        List<StudentRecord> raw = List.of(new StudentRecord("ST-1", "Анна", 90), new StudentRecord("ST-2", "Борис", 70),
                new StudentRecord("ST-1", "Анна (дубль)", 90));
        Set<StudentRecord> unique = new LinkedHashSet<>(raw);
        System.out.println("  1) List -> Set: " + raw.size() + " -> " + unique.size());
        // 2) операції над множинами
        Set<Integer> a = new LinkedHashSet<>(List.of(1, 2, 3, 4));
        Set<Integer> b = new LinkedHashSet<>(List.of(3, 4, 5));
        System.out.println("  2) union = " + SetMathUtils.union(a, b) + ", intersection = " + SetMathUtils.intersection(a, b));
        // 3) безпечне очищення + власний Iterable
        List<Integer> data = new ArrayList<>(List.of(5, -1, 8, -3, 2));
        data.removeIf(n -> n < 0);
        int sum = 0;
        for (double d : new ArithmeticProgression(1, 1, 4)) {
            sum += (int) d;
        }
        System.out.println("  3) після очищення: " + data + ", сума прогресії 1..4 = " + sum);
        // 4) поліморфізм
        List<AbstractShape> shapes = List.of(new Circle("c", 1), new FixedStampSquare("s", 2));
        for (AbstractShape s : shapes) {
            System.out.println("  4) " + s + (s instanceof Scalable ? " [Scalable]" : " [final-клас, без Scalable]"));
        }
    }

    static void task40() {
        header(40, "Архітектурний підсумок та Push у GitHub");
        runFinalSummary();
        System.out.println("Перед здачею: Build -> Rebuild Project, потім у терміналі:");
        System.out.println("  git status");
        System.out.println("  git add src/semester1/practice12/");
        System.out.println("  git commit -m \"feat(practice12): complete 40 tasks on Set, Iterator and OOP review\"");
        System.out.println("  git push");
    }
}
