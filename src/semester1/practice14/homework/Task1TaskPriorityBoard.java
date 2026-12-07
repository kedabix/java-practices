package semester1.practice14.homework;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

/**
 * Домашня робота №14, Завдання 1 (2 бали): дошка пріоритетів задач.
 * EnumMap&lt;Priority, ArrayList&lt;String&gt;&gt;, заборона null-ключа, видалення через Iterator.remove().
 */
public class Task1TaskPriorityBoard {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        TaskBoard board = new TaskBoard();
        board.addTask(Priority.LOW, "Оновити README проєкту");
        board.addTask(Priority.LOW, "Очистити старі логи [DONE]");
        board.addTask(Priority.MEDIUM, "Додати unit-тести для сервісу");
        board.addTask(Priority.MEDIUM, "Налаштувати GitHub Actions [DONE]");
        board.addTask(Priority.HIGH, "Оптимізувати SQL-запит");
        board.addTask(Priority.HIGH, "Виправити баг авторизації [DONE]");
        board.addTask(Priority.CRITICAL, "Усунути витік пам'яті на проді");
        board.addTask(Priority.CRITICAL, "Відновити резервну копію БД [DONE]");

        System.out.println("================ ДОШКА ПРІОРИТЕТІВ ЗАДАЧ (ENUMMAP + ITERATOR) ================");
        System.out.println("[1. ПОЧАТКОВИЙ СТАН ДОШКИ (ПОРЯДОК ENUM: LOW -> CRITICAL)]:");
        board.printBoard();
        System.out.println("  Загальна кількість задач на дошці: " + board.getTotalTasks());

        System.out.println("\n[2. ПЕРЕВІРКА ЗАБОРОНИ NULL-КЛЮЧА В ENUMMAP]:");
        System.out.println("  \u274C Спроба виконати board.put(null, ...):");
        try {
            board.putRaw(null, new ArrayList<>());
        } catch (NullPointerException e) {
            System.out.println("  \u26A1 Перехоплено NullPointerException! EnumMap не дозволяє null-ключі (індексація за enum.ordinal()).");
        }

        System.out.println("\n[3. БЕЗПЕЧНЕ ОЧИЩЕННЯ ВИКОНАНИХ ЗАДАЧ ([DONE]) ЧЕРЕЗ ITERATOR.REMOVE()]:");
        int removed = board.removeCompleted();
        System.out.println("  Всього очищено виконаних задач: " + removed);

        System.out.println("\n[4. АКТУАЛЬНИЙ СТАН ДОШКИ ПІСЛЯ ОЧИЩЕННЯ]:");
        board.printBoard();
        System.out.println("  Залишилося активних задач: " + board.getTotalTasks());
        System.out.println("===============================================================================");
    }

    /**
     * Обходить усі списки дошки та через явний Iterator&lt;String&gt; видаляє задачі з маркером [DONE].
     * Повертає кількість видалених задач.
     */
    public static int removeCompletedTasks(EnumMap<Priority, ArrayList<String>> board) {
        int removed = 0;
        for (Map.Entry<Priority, ArrayList<String>> entry : board.entrySet()) {
            Iterator<String> it = entry.getValue().iterator();
            while (it.hasNext()) {
                String task = it.next();
                if (task.contains("[DONE]")) {
                    System.out.printf("  \uD83D\uDDD1\uFE0F %-10s Видалено через Iterator.remove(): %s%n",
                            "[" + entry.getKey() + "]", task);
                    it.remove(); // безпечне видалення: ConcurrentModificationException неможливий
                    removed++;
                }
            }
        }
        return removed;
    }
}

/** Фіксовані рівні пріоритету, порядок оголошення = порядок у EnumMap. */
enum ФPriority {
    LOW, MEDIUM, HIGH, CRITICAL
}

/** Дошка задач на базі EnumMap (компактний масив за ordinal(), O(1), без хеш-колізій). */
class TaskBoard {
    private final EnumMap<Priority, ArrayList<String>> board = new EnumMap<>(Priority.class);

    public TaskBoard() {
        for (Priority p : Priority.values()) {
            board.put(p, new ArrayList<>()); // списки для всіх пріоритетів готові заздалегідь
        }
    }

    /** Безпечно додає задачу; якщо списку ще немає, він створюється. */
    public void addTask(Priority priority, String task) {
        if (priority == null || task == null || task.isBlank()) {
            return;
        }
        board.computeIfAbsent(priority, p -> new ArrayList<>()).add(task);
    }

    public int getTasksCount(Priority priority) {
        return board.getOrDefault(priority, new ArrayList<>()).size();
    }

    public int getTotalTasks() {
        int total = 0;
        for (Priority p : Priority.values()) {
            total += getTasksCount(p);
        }
        return total;
    }

    public int removeCompleted() {
        return Task1TaskPriorityBoard.removeCompletedTasks(board);
    }

    /** Лише для демонстрації заборони null-ключа в EnumMap. */
    void putRaw(Priority priority, ArrayList<String> tasks) {
        board.put(priority, tasks);
    }

    public void printBoard() {
        for (Map.Entry<Priority, ArrayList<String>> e : board.entrySet()) {
            System.out.printf("  %-10s (%d шт.): %s%n", "[" + e.getKey() + "]", e.getValue().size(), e.getValue());
        }
    }
}
