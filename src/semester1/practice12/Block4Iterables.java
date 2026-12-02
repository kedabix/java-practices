package semester1.practice12;

import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

// =====================================================================
// БЛОК 4 (Завдання 25–32): власний Iterable<T> та повторення ООП
// =====================================================================

/** Завдання 25: арифметична прогресія без масиву в пам'яті, O(1) пам'яті. */
final class ArithmeticProgression implements Iterable<Double> {
    private final double first;
    private final double step;
    private final int count;

    public ArithmeticProgression(double first, double step, int count) {
        if (count < 0) {
            throw new IllegalArgumentException("count не може бути від'ємним");
        }
        this.first = first;
        this.step = step;
        this.count = count;
    }

    public int getCount() {
        return count;
    }

    /** S_n = n * (2*a0 + (n-1)*d) / 2. */
    public double analyticSum() {
        return count * (2 * first + (count - 1) * step) / 2.0;
    }

    @Override
    public Iterator<Double> iterator() {
        return new Iterator<>() {
            private int k = 0;

            @Override
            public boolean hasNext() {
                return k < count;
            }

            @Override
            public Double next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                return first + (k++) * step; // a_k = a_0 + k*d
            }
        };
    }
}

/** Завдання 26: незмінний трек. */
final class Song {
    private final String title;
    private final String artist;
    private final int durationSec;

    public Song(String title, String artist, int durationSec) {
        this.title = title;
        this.artist = artist;
        this.durationSec = durationSec;
    }

    public int getDurationSec() {
        return durationSec;
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Song s && title.equals(s.title) && artist.equals(s.artist);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, artist);
    }

    @Override
    public String toString() {
        return artist + " - " + title + " (" + durationSec + " с)";
    }
}

/** Завдання 26: плейлист з унікальними треками, захисним копіюванням та безпечним ітератором. */
class Playlist implements Iterable<Song> {
    private final Set<Song> tracks = new LinkedHashSet<>();

    public boolean addTrack(Song song) {
        return song != null && tracks.add(song);
    }

    public Set<Song> getTracksCopy() {
        return new LinkedHashSet<>(tracks);
    }

    public int size() {
        return tracks.size();
    }

    /** Ітератор лише для читання: it.remove() кине UnsupportedOperationException. */
    @Override
    public Iterator<Song> iterator() {
        return Collections.unmodifiableSet(tracks).iterator();
    }
}

/** Завдання 27: абстрактна фігура. */
abstract class AbstractShape {
    private final String name;

    public AbstractShape(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract double area();

    @Override
    public String toString() {
        return String.format("%s (площа %.2f)", name, area());
    }
}

interface Scalable {
    void scale(double factor);
}

class Circle extends AbstractShape implements Scalable {
    private double radius;

    public Circle(String name, double radius) {
        super(name);
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public void scale(double factor) {
        radius *= factor;
    }
}

class Rectangle extends AbstractShape implements Scalable {
    private double width;
    private double height;

    public Rectangle(String name, double width, double height) {
        super(name);
        this.width = width;
        this.height = height;
    }

    @Override
    public double area() {
        return width * height;
    }

    @Override
    public void scale(double factor) {
        width *= factor;
        height *= factor;
    }
}

/** Фіксований штамп: не реалізує Scalable, масштабувати не можна. */
final class FixedStampSquare extends AbstractShape {
    private final double side;

    public FixedStampSquare(String name, double side) {
        super(name);
        this.side = side;
    }

    @Override
    public double area() {
        return side * side;
    }
}

/** Завдання 28: фінансовий актив, ключ = ticker. */
abstract class FinancialAsset {
    private final String ticker;
    protected double investedAmount;

    public FinancialAsset(String ticker, double investedAmount) {
        this.ticker = ticker;
        this.investedAmount = investedAmount;
    }

    public String getTicker() {
        return ticker;
    }

    public abstract double annualYieldPercent();

    /** final: схема розрахунку прибутку не може бути перевизначена в підкласах. */
    public final double calculateAnnualProfit() {
        return investedAmount * annualYieldPercent() / 100.0;
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof FinancialAsset a && ticker.equals(a.ticker);
    }

    @Override
    public int hashCode() {
        return ticker.hashCode();
    }

    @Override
    public String toString() {
        return String.format("%s %s: %.0f грн під %.1f%%", getClass().getSimpleName(), ticker,
                investedAmount, annualYieldPercent());
    }
}

class GovernmentBond extends FinancialAsset {
    private final double couponPercent;

    public GovernmentBond(String ticker, double investedAmount, double couponPercent) {
        super(ticker, investedAmount);
        this.couponPercent = couponPercent;
    }

    @Override
    public double annualYieldPercent() {
        return couponPercent;
    }
}

class TechStock extends FinancialAsset {
    private final double expectedGrowthPercent;
    private final double dividendPercent;

    public TechStock(String ticker, double investedAmount, double expectedGrowthPercent, double dividendPercent) {
        super(ticker, investedAmount);
        this.expectedGrowthPercent = expectedGrowthPercent;
        this.dividendPercent = dividendPercent;
    }

    @Override
    public double annualYieldPercent() {
        return expectedGrowthPercent + dividendPercent;
    }
}

/** Завдання 29: генератор простих чисел як Iterable. */
class PrimeNumberGenerator implements Iterable<Integer> {
    private final int maxLimit;

    public PrimeNumberGenerator(int maxLimit) {
        this.maxLimit = maxLimit;
    }

    static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }
        for (int d = 2; (long) d * d <= n; d++) {
            if (n % d == 0) {
                return false;
            }
        }
        return true;
    }

    @Override
    public Iterator<Integer> iterator() {
        return new Iterator<>() {
            private int candidate = 2;

            @Override
            public boolean hasNext() {
                while (candidate <= maxLimit && !isPrime(candidate)) {
                    candidate++;
                }
                return candidate <= maxLimit;
            }

            @Override
            public Integer next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                return candidate++;
            }
        };
    }
}

/** Завдання 30: фільтр елементів. */
interface ElementFilter<T> {
    boolean accept(T element);
}

/** Завдання 30: ітератор-декоратор, видає лише елементи, які пройшли фільтр. */
class FilteredIterator<T> implements Iterator<T> {
    private final Iterator<T> source;
    private final ElementFilter<T> filter;
    private T nextElement;
    private boolean ready;

    public FilteredIterator(Iterator<T> source, ElementFilter<T> filter) {
        this.source = source;
        this.filter = filter;
    }

    /** Попередній пошук наступного підходящого елемента. */
    private void advance() {
        while (!ready && source.hasNext()) {
            T candidate = source.next();
            if (filter.accept(candidate)) {
                nextElement = candidate;
                ready = true;
            }
        }
    }

    @Override
    public boolean hasNext() {
        advance();
        return ready;
    }

    @Override
    public T next() {
        advance();
        if (!ready) {
            throw new NoSuchElementException();
        }
        ready = false;
        return nextElement;
    }
}

/** Завдання 31: книга, ключ = isbn. */
final class Book {
    private final String isbn;
    private final String title;
    private final int year;

    public Book(String isbn, String title, int year) {
        this.isbn = isbn;
        this.title = title;
        this.year = year;
    }

    public String getTitle() {
        return title;
    }

    public int getYear() {
        return year;
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Book b && isbn.equals(b.isbn);
    }

    @Override
    public int hashCode() {
        return isbn.hashCode();
    }

    @Override
    public String toString() {
        return title + " (" + year + ", ISBN " + isbn + ")";
    }

    /** Спочатку нові книги (рік за спаданням), потім за назвою. */
    static final Comparator<Book> BY_YEAR_DESC_THEN_TITLE =
            Comparator.comparingInt(Book::getYear).reversed().thenComparing(Book::getTitle);
}

/** Завдання 32: датчик розумного дому. */
abstract class AbstractSensor {
    private final String sensorId;
    private boolean active;

    public AbstractSensor(String sensorId, boolean active) {
        this.sensorId = sensorId;
        this.active = active;
    }

    public String getSensorId() {
        return sensorId;
    }

    public boolean isActive() {
        return active;
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof AbstractSensor s && sensorId.equals(s.sensorId);
    }

    @Override
    public int hashCode() {
        return sensorId.hashCode();
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " " + sensorId + (active ? " [online]" : " [OFFLINE]");
    }
}

interface Calibratable {
    void calibrate();
}

class TempSensor extends AbstractSensor implements Calibratable {
    public TempSensor(String id, boolean active) {
        super(id, active);
    }

    @Override
    public void calibrate() {
        System.out.println("    Калібрування " + getSensorId() + ": підлаштовано нуль температури");
    }
}

class MotionSensor extends AbstractSensor {
    public MotionSensor(String id, boolean active) {
        super(id, active);
    }
}

class SmokeSensor extends AbstractSensor implements Calibratable {
    public SmokeSensor(String id, boolean active) {
        super(id, active);
    }

    @Override
    public void calibrate() {
        System.out.println("    Калібрування " + getSensorId() + ": перевірено чутливість оптичної камери");
    }
}

/** Завдання 32: хаб, який можна обходити циклом for-each. */
class SmartHomeHub implements Iterable<AbstractSensor> {
    private final Set<AbstractSensor> sensors = new LinkedHashSet<>();

    public boolean addSensor(AbstractSensor sensor) {
        return sensor != null && sensors.add(sensor);
    }

    public int removeOfflineSensors() {
        int removed = 0;
        Iterator<AbstractSensor> it = sensors.iterator();
        while (it.hasNext()) {
            if (!it.next().isActive()) {
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    public void calibrateAllSupported() {
        for (AbstractSensor s : sensors) {
            if (s instanceof Calibratable c) {
                c.calibrate();
            }
        }
    }

    public int size() {
        return sensors.size();
    }

    @Override
    public Iterator<AbstractSensor> iterator() {
        return Collections.unmodifiableSet(sensors).iterator();
    }
}
