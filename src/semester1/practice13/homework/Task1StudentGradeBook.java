package semester1.practice13.homework;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Домашня робота №13, Завдання 1 (2 бали): електронний журнал студента.
 * Інкапсуляція, HashMap&lt;String, Integer&gt;, захисна копія, видалення через Iterator.
 */
public class Task1StudentGradeBook {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        StudentGradeBook book = new StudentGradeBook("Олександр Коваленко");
        book.setGrade("Java", 95);
        book.setGrade("Алгоритми", 82);
        book.setGrade("Вища математика", 54);
        book.setGrade("Бази даних", 89);
        book.setGrade("Фізика", 48);

        System.out.println("================ \uD83C\uDF93 ЕЛЕКТРОННИЙ ЖУРНАЛ СТУДЕНТА ================");
        System.out.println("Студент: " + book.getStudentName());
        if (!book.setGrade("Java", 120)) {
            System.out.println("  \u26A0\uFE0F Відхилено некоректну оцінку: Java -> 120");
        }

        System.out.println("\n--- Стан до відсіву (" + book.getGradesCopy().size() + " предметів) ---");
        System.out.printf("  \u2022 Середній бал:      %.2f%n", book.getAverageGrade());
        System.out.println("  \u2022 Найкращий предмет: " + book.getBestSubject() + " (" + book.getGrade(book.getBestSubject()) + ")");
        System.out.println("  \u2022 Оцінка з \"Англійська\" (getOrDefault): " + book.getGrade("Англійська"));

        System.out.println("\n--- Очищення нескладених предметів (< 60) через Iterator ---");
        // назви майбутніх «вильотів» беремо із захисної копії, до видалення
        List<String> failing = new ArrayList<>();
        for (Map.Entry<String, Integer> e : book.getGradesCopy().entrySet()) {
            if (e.getValue() < 60) {
                failing.add(e.getKey());
            }
        }
        Collections.sort(failing);
        int removed = book.removeFailingSubjects(60);
        System.out.println("  \uD83D\uDDD1\uFE0F Видалено предметів: " + removed + " (" + String.join(", ", failing) + ")");
        System.out.println("  \u2022 Залишилось предметів: " + book.getGradesCopy().size());
        System.out.printf("  \u2022 Новий середній бал:   %.2f%n", book.getAverageGrade());

        System.out.println("\n--- Перевірка захисної копії ---");
        HashMap<String, Integer> copy = book.getGradesCopy();
        copy.clear();
        System.out.println("  Розмір copy після clear(): " + copy.size() + " | Розмір у журналі: "
                + book.getGradesCopy().size() + " \u2705");
        System.out.println("================================================================");
    }
}

/** Журнал оцінок одного студента: назва предмету -> бал (0..100). */
class StudentGradeBook {
    private String studentName;
    private HashMap<String, Integer> grades = new HashMap<>();

    public StudentGradeBook(String studentName) {
        this.studentName = studentName;
    }

    public String getStudentName() {
        return studentName;
    }

    /** Зберігає оцінку, якщо предмет не порожній і бал у межах 0..100. */
    public boolean setGrade(String subject, int score) {
        if (subject == null || subject.isBlank() || score < 0 || score > 100) {
            return false;
        }
        grades.put(subject, score);
        return true;
    }

    public int getGrade(String subject) {
        return grades.getOrDefault(subject, 0);
    }

    public double getAverageGrade() {
        if (grades.isEmpty()) {
            return 0.0;
        }
        int sum = 0;
        for (int score : grades.values()) {
            sum += score;
        }
        return (double) sum / grades.size();
    }

    public String getBestSubject() {
        String best = "Немає";
        int bestScore = -1;
        for (Map.Entry<String, Integer> e : grades.entrySet()) {
            if (e.getValue() > bestScore) {
                bestScore = e.getValue();
                best = e.getKey();
            }
        }
        return best;
    }

    /** Видаляє через Iterator усі предмети з балом нижче minPassScore; повертає кількість. */
    public int removeFailingSubjects(int minPassScore) {
        int removed = 0;
        Iterator<Map.Entry<String, Integer>> it = grades.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue() < minPassScore) {
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    /** Захисна копія: зовнішній код не зможе зіпсувати внутрішню мапу. */
    public HashMap<String, Integer> getGradesCopy() {
        return new HashMap<>(grades);
    }
}
