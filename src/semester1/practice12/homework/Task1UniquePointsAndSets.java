package semester1.practice12.homework;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/**
 * Домашня робота №12, Завдання 1 (2 бали): геодезичний радар.
 * Унікальні точки Point2D, неруйнівні операції над HashSet, фільтрація через Iterator.
 */
public class Task1UniquePointsAndSets {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        ArrayList<Point2D> rawA = new ArrayList<>(List.of(
                new Point2D(0, 0), new Point2D(3, 4), new Point2D(1, 2), new Point2D(3, 4),
                new Point2D(6, 8), new Point2D(5, 0), new Point2D(1, 2)));
        ArrayList<Point2D> rawB = new ArrayList<>(List.of(
                new Point2D(3, 4), new Point2D(5, 0), new Point2D(2, 2), new Point2D(8, 6),
                new Point2D(2, 2), new Point2D(0, 10)));

        // LinkedHashSet це теж HashSet, але зберігає порядок вставки, тому вивід передбачуваний
        HashSet<Point2D> setA = new LinkedHashSet<>(rawA);
        HashSet<Point2D> setB = new LinkedHashSet<>(rawB);

        System.out.println("================ \uD83D\uDCE1 ГЕОДЕЗИЧНИЙ РАДАР: HASHSET ТА ITERATOR \uD83D\uDCE1 ================");
        System.out.println("Сенсор A: отримано " + rawA.size() + " точок -> унікальних (HashSet): " + setA.size() + " " + setA);
        System.out.println("Сенсор B: отримано " + rawB.size() + " точок -> унікальних (HashSet): " + setB.size() + " " + setB);

        HashSet<Point2D> union = PointSetUtils.union(setA, setB);
        HashSet<Point2D> intersection = PointSetUtils.intersection(setA, setB);
        HashSet<Point2D> difference = PointSetUtils.difference(setA, setB);

        System.out.println("\n--- Операції над множинами (HashSet) ---");
        System.out.println("Об'єднання (A U B) [" + union.size() + "]:  " + union);
        System.out.println("Перетин (A \u2229 B) [" + intersection.size() + "]:     " + intersection);
        System.out.println("Різниця (A \\ B) [" + difference.size() + "]:     " + difference);

        System.out.println("\n--- Фільтрація через Iterator (R_max = 7.0) ---");
        int removed = PointSetUtils.removeFarPoints(union, 7.0);
        System.out.println("Видалено точок поза радіусом: " + removed);
        // для красивого виводу сортуємо за відстанню від початку координат
        List<Point2D> remaining = new ArrayList<>(union);
        remaining.sort(Comparator.comparingDouble(Point2D::distanceFromOrigin).thenComparingInt(Point2D::getX));
        System.out.println("Залишилось у зоні [" + union.size() + "]:   " + remaining);
        System.out.println("==============================================================================");
    }
}

/** Незмінна точка на площині з коректним контрактом equals/hashCode. */
class Point2D {
    private final int x;
    private final int y;

    public Point2D(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public double distanceFromOrigin() {
        return Math.sqrt((double) x * x + (double) y * y);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Point2D other)) {
            return false;
        }
        return x == other.x && y == other.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    @Override
    public String toString() {
        return "(" + x + "; " + y + ")";
    }
}

/** Утиліти для множин точок. */
class PointSetUtils {
    private PointSetUtils() {
    }

    /** A U B, вхідні множини не змінюються. */
    public static HashSet<Point2D> union(HashSet<Point2D> a, HashSet<Point2D> b) {
        HashSet<Point2D> result = new LinkedHashSet<>(a);
        result.addAll(b);
        return result;
    }

    /** A n B. */
    public static HashSet<Point2D> intersection(HashSet<Point2D> a, HashSet<Point2D> b) {
        HashSet<Point2D> result = new LinkedHashSet<>(a);
        result.retainAll(b);
        return result;
    }

    /** A \ B. */
    public static HashSet<Point2D> difference(HashSet<Point2D> a, HashSet<Point2D> b) {
        HashSet<Point2D> result = new LinkedHashSet<>(a);
        result.removeAll(b);
        return result;
    }

    /** Видаляє через Iterator.remove() точки далі за maxRadius і повертає їх кількість. */
    public static int removeFarPoints(HashSet<Point2D> points, double maxRadius) {
        int removed = 0;
        Iterator<Point2D> it = points.iterator();
        while (it.hasNext()) {
            if (it.next().distanceFromOrigin() > maxRadius) {
                it.remove();
                removed++;
            }
        }
        return removed;
    }
}
