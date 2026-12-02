package semester1.practice13;

import java.util.HashMap;
import java.util.Objects;

// =====================================================================
// Допоміжні класи для завдань 19–28 практичної роботи №13
// =====================================================================

/** Завдання 19: студент, ключ у мапі = id. */
class Student {
    private final String id;
    private final String fullName;
    private double gpa;

    public Student(String id, String fullName, double gpa) {
        this.id = id;
        this.fullName = fullName;
        this.gpa = gpa;
    }

    public String getId() {
        return id;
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

    @Override
    public String toString() {
        return String.format("%s %s (GPA %.1f)", id, fullName, gpa);
    }
}

/**
 * Завдання 20: незмінна точка, яка використовується як КЛЮЧ у HashMap.
 * Поля x та y оголошено final: якщо змінити їх після вставки в мапу, змінився б hashCode,
 * і запис став би «невидимим» для get() (лежав би у «чужому» кошику хеш-таблиці).
 */
final class Point2D {
    private final int x;
    private final int y;

    public Point2D(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        return o instanceof Point2D p && x == p.x && y == p.y;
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

/** Завдання 21: менеджер налаштувань із захисною копією мапи. */
class ConfigManager {
    private final HashMap<String, String> params = new HashMap<>();

    public void setParam(String key, String value) {
        if (key == null || key.isBlank()) {
            return;
        }
        params.put(key, value);
    }

    public String getParam(String key, String defaultValue) {
        return params.getOrDefault(key, defaultValue);
    }

    public HashMap<String, String> getAllParamsCopy() {
        return new HashMap<>(params);
    }

    public int size() {
        return params.size();
    }
}

/** Завдання 22: товар. */
class Product {
    private final String sku;
    private final String name;
    private final double price;

    public Product(String sku, String name, double price) {
        this.sku = sku;
        this.name = name;
        this.price = price;
    }

    public String getSku() {
        return sku;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return String.format("%s %s (%.2f грн)", sku, name, price);
    }
}

/** Завдання 22: каталог (композиція: каталог ВОЛОДІЄ мапою товарів). */
class StoreCatalog {
    private final HashMap<String, Product> productsBySku = new HashMap<>();

    public boolean addProduct(Product p) {
        if (p == null || productsBySku.containsKey(p.getSku())) {
            return false;
        }
        productsBySku.put(p.getSku(), p);
        return true;
    }

    public Product findBySku(String sku) {
        return productsBySku.get(sku);
    }

    /** Видаляє товари дорожчі за maxPrice через Iterator; повертає кількість видалених. */
    public int removeExpensive(double maxPrice) {
        int removed = 0;
        java.util.Iterator<java.util.Map.Entry<String, Product>> it = productsBySku.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue().getPrice() > maxPrice) {
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    public double getAveragePrice() {
        if (productsBySku.isEmpty()) {
            return 0.0;
        }
        double sum = 0;
        for (Product p : productsBySku.values()) {
            sum += p.getPrice();
        }
        return sum / productsBySku.size();
    }

    public int size() {
        return productsBySku.size();
    }
}

/** Завдання 23: абстрактна фігура. */
abstract class Shape {
    private final String id;

    public Shape(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public abstract double getArea();

    @Override
    public String toString() {
        return String.format("%s %s (площа %.2f)", getClass().getSimpleName(), id, getArea());
    }
}

class Circle extends Shape {
    private final double radius;

    public Circle(String id, double radius) {
        super(id);
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {
    private final double width;
    private final double height;

    public Rectangle(String id, double width, double height) {
        super(id);
        this.width = width;
        this.height = height;
    }

    @Override
    public double getArea() {
        return width * height;
    }
}

/** Завдання 24: команда. */
interface Command {
    void execute();
}

class HelpCommand implements Command {
    @Override
    public void execute() {
        System.out.println("  Доступні команди: /help, /status, /version");
    }
}

class StatusCommand implements Command {
    @Override
    public void execute() {
        System.out.println("  Статус: усі системи працюють нормально");
    }
}

class VersionCommand implements Command {
    @Override
    public void execute() {
        System.out.println("  Версія застосунку: 1.0.0 (Java 21)");
    }
}

/** Завдання 27: двовимірний вектор. */
class Vector2D {
    private final double x;
    private final double y;

    public Vector2D(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double length() {
        return Math.sqrt(x * x + y * y);
    }

    @Override
    public String toString() {
        return "<" + x + ", " + y + ">";
    }
}

/** Завдання 28: транзакція (amount > 0 поповнення, < 0 списання). */
class Transaction {
    private final String client;
    private final double amount;

    public Transaction(String client, double amount) {
        this.client = client;
        this.amount = amount;
    }

    public String getClient() {
        return client;
    }

    public double getAmount() {
        return amount;
    }
}
