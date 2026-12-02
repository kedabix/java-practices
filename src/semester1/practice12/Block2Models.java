package semester1.practice12;

import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

// =====================================================================
// БЛОК 2–3 (Завдання 9–19): математика множин, контракт equals/hashCode,
// Comparable, змінюваний ключ та сесії для очищення через Iterator
// =====================================================================

/** Завдання 9: утиліти теорії множин. Вихідні множини НЕ змінюються. */
final class SetMathUtils {
    private SetMathUtils() {
    }

    public static <T> Set<T> union(Set<T> a, Set<T> b) {
        Set<T> result = new LinkedHashSet<>(a);
        result.addAll(b);
        return result;
    }

    public static <T> Set<T> intersection(Set<T> a, Set<T> b) {
        Set<T> result = new LinkedHashSet<>(a);
        result.retainAll(b);
        return result;
    }

    public static <T> Set<T> difference(Set<T> a, Set<T> b) {
        Set<T> result = new LinkedHashSet<>(a);
        result.removeAll(b);
        return result;
    }

    /** A triangle B = (A U B) \ (A n B). */
    public static <T> Set<T> symmetricDifference(Set<T> a, Set<T> b) {
        Set<T> result = union(a, b);
        result.removeAll(intersection(a, b));
        return result;
    }
}

/** Завдання 12: точка БЕЗ equals/hashCode: кожен об'єкт «унікальний» за адресою. */
class BrokenPoint2D {
    private final int x;
    private final int y;

    public BrokenPoint2D(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public String toString() {
        return "(" + x + "; " + y + ")";
    }
}

/** Завдання 12: точка з коректним контрактом equals/hashCode. */
class ValidPoint2D {
    private final int x;
    private final int y;

    public ValidPoint2D(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ValidPoint2D other)) {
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

/** Завдання 13 (використовується також у завданні 30): запис студента, ключ = studentId. */
class StudentRecord {
    private final String studentId;
    private String fullName;
    private double gpa;

    public StudentRecord(String studentId, String fullName, double gpa) {
        this.studentId = studentId;
        this.fullName = fullName;
        this.gpa = gpa;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getFullName() {
        return fullName;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    /** equals/hashCode ТІЛЬКИ за незмінним первинним ключем. */
    @Override
    public boolean equals(Object o) {
        return o instanceof StudentRecord other && studentId.equals(other.studentId);
    }

    @Override
    public int hashCode() {
        return studentId.hashCode();
    }

    @Override
    public String toString() {
        return String.format("%s %s (GPA %.1f)", studentId, fullName, gpa);
    }
}

/** Завдання 14: змінюваний ключ, небезпечний для HashSet. */
class MutableTag {
    private String label;

    public MutableTag(String label) {
        this.label = label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof MutableTag other && Objects.equals(label, other.label);
    }

    @Override
    public int hashCode() {
        return Objects.hash(label);
    }

    @Override
    public String toString() {
        return "MutableTag(" + label + ")";
    }
}

/** Завдання 15: сервер, природний порядок за пінгом, а потім за ім'ям. */
class ServerNode implements Comparable<ServerNode> {
    private final String hostName;
    private final int pingMs;
    private final double cpuLoad;

    public ServerNode(String hostName, int pingMs, double cpuLoad) {
        this.hostName = hostName;
        this.pingMs = pingMs;
        this.cpuLoad = cpuLoad;
    }

    public String getHostName() {
        return hostName;
    }

    public int getPingMs() {
        return pingMs;
    }

    public double getCpuLoad() {
        return cpuLoad;
    }

    @Override
    public int compareTo(ServerNode other) {
        int byPing = Integer.compare(pingMs, other.pingMs);
        // при однаковому пінгу порівнюємо імена, інакше TreeSet «з'їсть» різні сервери
        return byPing != 0 ? byPing : hostName.compareTo(other.hostName);
    }

    @Override
    public String toString() {
        return String.format("%s [ping=%d мс, CPU=%.0f%%]", hostName, pingMs, cpuLoad);
    }
}

/** Завдання 16: незмінний цілочисельний вектор. */
final class IntVector2D {
    private final int dx;
    private final int dy;

    public IntVector2D(int dx, int dy) {
        this.dx = dx;
        this.dy = dy;
    }

    public int dotProduct(IntVector2D other) {
        return dx * other.dx + dy * other.dy;
    }

    public double norm() {
        return Math.sqrt((double) dx * dx + (double) dy * dy);
    }

    public boolean isZero() {
        return dx == 0 && dy == 0;
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof IntVector2D v && dx == v.dx && dy == v.dy;
    }

    @Override
    public int hashCode() {
        return Objects.hash(dx, dy);
    }

    @Override
    public String toString() {
        return "<" + dx + ", " + dy + ">";
    }
}

/** Завдання 19: сесія користувача, ключ = token. */
class UserSession {
    private final String token;
    private final int idleMinutes;

    public UserSession(String token, int idleMinutes) {
        this.token = token;
        this.idleMinutes = idleMinutes;
    }

    public String getToken() {
        return token;
    }

    public int getIdleMinutes() {
        return idleMinutes;
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof UserSession s && token.equals(s.token);
    }

    @Override
    public int hashCode() {
        return token.hashCode();
    }

    @Override
    public String toString() {
        return token + " (простій " + idleMinutes + " хв)";
    }
}
