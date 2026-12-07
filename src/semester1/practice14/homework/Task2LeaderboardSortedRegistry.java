package semester1.practice14.homework;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/**
 * Домашня робота №14, Завдання 2 (3 бали): рейтингова таблиця гравців.
 * HashMap (пошук за ніком O(1)) + TreeMap з reverseOrder (рейтинг O(log n)), захисна копія.
 */
public class Task2LeaderboardSortedRegistry {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        LeaderboardRegistry registry = new LeaderboardRegistry();
        registry.registerOrUpdatePlayer("CyberWolf", 1450);
        registry.registerOrUpdatePlayer("NovaStar", 2100);
        registry.registerOrUpdatePlayer("ByteNinja", 1820);
        registry.registerOrUpdatePlayer("PixelQueen", 2480);
        registry.registerOrUpdatePlayer("ShadowFox", 1290);
        registry.registerOrUpdatePlayer("IronByte", 1960);

        System.out.println("================ РЕЙТИНГОВА ТАБЛИЦЯ ГРАВЦІВ (HASHMAP + TREEMAP) ================");
        System.out.println("[1. РЕЄСТРАЦІЯ 6 ГРАВЦІВ ТА ОНОВЛЕННЯ РАХУНКУ]:");
        System.out.println("  Додано 6 гравців у HashMap (O(1)) та TreeMap з reverseOrder (O(log n)).");
        int oldScore = registry.getScore("ByteNinja");
        registry.registerOrUpdatePlayer("ByteNinja", 2220);
        System.out.println("  \u2B06\uFE0F Оновлено рахунок гравця 'ByteNinja': " + oldScore + " -> 2220 (старий ключ "
                + oldScore + " видалено з TreeMap)");

        System.out.println("\n[2. МИТТЄВИЙ ПОШУК БАЛІВ ЗА НІКНЕЙМОМ (HASHMAP, O(1))]:");
        System.out.println("  Бали гравця 'NovaStar':    " + registry.getScore("NovaStar"));
        System.out.println("  Бали гравця 'GhostPlayer': " + registry.getScore("GhostPlayer") + " (гравця не знайдено)");

        System.out.println("\n[3. ВІДСОРТОВАНИЙ РЕЙТИНГ ТА НАВІГАЦІЯ (TREEMAP, O(log n))]:");
        System.out.println("  Повний рейтинг за спаданням (" + registry.getPlayerCount() + " гравців):");
        registry.printTopPlayers(registry.getPlayerCount());
        Map.Entry<Integer, String> first = registry.getLeaderEntry();
        Map.Entry<Integer, String> last = registry.getLastPlaceEntry();
        System.out.println("  \uD83C\uDFC6 Лідер турніру (firstEntry):    " + first.getValue() + " (" + first.getKey() + ")");
        System.out.println("  \uD83D\uDCC9 Останнє місце (lastEntry):     " + last.getValue() + " (" + last.getKey() + ")");
        System.out.println("  \uD83C\uDFAF ТОП-3 гравців:                 " + registry.getTopPlayers(3));
        Map<Integer, String> range = registry.getPlayersInScoreRange(2300, 1800);
        System.out.println("  \uD83D\uDCCA Діапазон балів [2300 .. 1800] (subMap): " + range + " (" + range.size() + " гравці)");

        System.out.println("\n[4. ПЕРЕВІРКА NULL-КЛЮЧА В TREEMAP ТА ЗАХИСНОЇ КОПІЇ]:");
        try {
            TreeMap<Integer, String> treeMap = new TreeMap<>(Collections.reverseOrder());
            treeMap.put(null, "Test");
        } catch (NullPointerException e) {
            System.out.println("  \u26A1 Спроба treeMap.put(null, \"Test\") перехоплена -> NullPointerException!");
        }
        System.out.println("  \uD83D\uDEE1\uFE0F Спроба злому через getScoresSnapshot().put(\"HACKER\", 99999)...");
        registry.getScoresSnapshot().put("HACKER", 99999);
        System.out.println("  Чи з'явився 'HACKER' у реєстрі? getScore(\"HACKER\") = " + registry.getScore("HACKER")
                + " | Реальний розмір реєстру: " + registry.getScoresSnapshot().size() + " (Захисна копія працює!)");
        System.out.println("================================================================================");
    }
}

/** Реєстр гравців: дві синхронно оновлювані мапи, повністю інкапсульовані. */
class LeaderboardRegistry {
    private final Map<String, Integer> playerScores = new HashMap<>();
    private final NavigableMap<Integer, String> rankedPlayers = new TreeMap<>(Collections.reverseOrder());

    public void registerOrUpdatePlayer(String nickname, int newScore) {
        if (nickname == null || nickname.isBlank()) {
            return;
        }
        Integer oldScore = playerScores.get(nickname);
        if (oldScore != null && nickname.equals(rankedPlayers.get(oldScore))) {
            rankedPlayers.remove(oldScore); // прибираємо «привида» зі старим рейтингом
        }
        playerScores.put(nickname, newScore);
        rankedPlayers.put(newScore, nickname);
    }

    /** Миттєвий пошук за O(1); -1, якщо гравця немає. */
    public int getScore(String nickname) {
        return playerScores.getOrDefault(nickname, -1);
    }

    public int getPlayerCount() {
        return playerScores.size();
    }

    /** Друкує перших limit лідерів (мапа вже відсортована за спаданням). */
    public void printTopPlayers(int limit) {
        int place = 1;
        for (Map.Entry<Integer, String> e : rankedPlayers.entrySet()) {
            if (place > limit) {
                break;
            }
            System.out.printf("    #%d | %-10s \u2014 %d балів%n", place, e.getValue(), e.getKey());
            place++;
        }
    }

    /** ТОП-N у вигляді списку «нік=бал». */
    public List<String> getTopPlayers(int limit) {
        List<String> top = new ArrayList<>();
        for (Map.Entry<Integer, String> e : rankedPlayers.entrySet()) {
            if (top.size() >= limit) {
                break;
            }
            top.add(e.getValue() + "=" + e.getKey());
        }
        return top;
    }

    public Map.Entry<Integer, String> getLeaderEntry() {
        return rankedPlayers.firstEntry();
    }

    public Map.Entry<Integer, String> getLastPlaceEntry() {
        return rankedPlayers.lastEntry();
    }

    /** Через reverseOrder перший аргумент має бути БІЛЬШИМ за другий. Повертає захисну копію. */
    public Map<Integer, String> getPlayersInScoreRange(int maxScore, int minScore) {
        return new LinkedHashMap<>(rankedPlayers.subMap(maxScore, true, minScore, true));
    }

    public Map<String, Integer> getScoresSnapshot() {
        return new HashMap<>(playerScores);
    }
}
