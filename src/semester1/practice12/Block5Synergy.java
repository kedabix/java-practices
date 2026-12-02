package semester1.practice12;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

// =====================================================================
// БЛОК 5 (Завдання 35–39): комплексна синергія тем
// =====================================================================

/** Завдання 35: лист. */
final class EmailMessage {
    private final String id;
    private final String senderDomain;
    private final String subject;
    private final double spamScore;

    public EmailMessage(String id, String senderDomain, String subject, double spamScore) {
        this.id = id;
        this.senderDomain = senderDomain;
        this.subject = subject;
        this.spamScore = spamScore;
    }

    public String getId() {
        return id;
    }

    public String getSenderDomain() {
        return senderDomain;
    }

    public double getSpamScore() {
        return spamScore;
    }

    @Override
    public String toString() {
        return String.format("%s | %s | \"%s\" | spam=%.2f", id, senderDomain, subject, spamScore);
    }
}

/** Завдання 36: незмінний інтервал на числовій прямій. */
final class Interval implements Comparable<Interval> {
    private final double start;
    private final double end;

    public Interval(double start, double end) {
        if (start > end) {
            throw new IllegalArgumentException("start не може бути більшим за end");
        }
        this.start = start;
        this.end = end;
    }

    public double getStart() {
        return start;
    }

    public double getEnd() {
        return end;
    }

    public double length() {
        return end - start;
    }

    @Override
    public int compareTo(Interval o) {
        int c = Double.compare(start, o.start);
        return c != 0 ? c : Double.compare(end, o.end);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Interval i && start == i.start && end == i.end;
    }

    @Override
    public int hashCode() {
        return Objects.hash(start, end);
    }

    @Override
    public String toString() {
        return String.format("[%.1f; %.1f]", start, end);
    }
}

/** Завдання 37: рейс, ключ = flightCode. */
abstract class AbstractFlight {
    private final String flightCode;
    private final int delayMinutes;

    public AbstractFlight(String flightCode, int delayMinutes) {
        this.flightCode = flightCode;
        this.delayMinutes = delayMinutes;
    }

    public String getFlightCode() {
        return flightCode;
    }

    public int getDelayMinutes() {
        return delayMinutes;
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof AbstractFlight f && flightCode.equals(f.flightCode);
    }

    @Override
    public int hashCode() {
        return flightCode.hashCode();
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " " + flightCode + " (затримка " + delayMinutes + " хв)";
    }
}

interface InternationalFlight {
    String getDestinationCountry();
}

class DomesticFlight extends AbstractFlight {
    public DomesticFlight(String code, int delayMinutes) {
        super(code, delayMinutes);
    }
}

class InternationalCharterFlight extends AbstractFlight implements InternationalFlight {
    private final String country;

    public InternationalCharterFlight(String code, int delayMinutes, String country) {
        super(code, delayMinutes);
        this.country = country;
    }

    @Override
    public String getDestinationCountry() {
        return country;
    }
}

/** Завдання 38: ордер, ключ = orderId. */
final class TradeOrder {
    private final String orderId;
    private final String pair;
    private final double price;
    private final double volume;

    public TradeOrder(String orderId, String pair, double price, double volume) {
        this.orderId = orderId;
        this.pair = pair;
        this.price = price;
        this.volume = volume;
    }

    public String getPair() {
        return pair;
    }

    public double getPrice() {
        return price;
    }

    public double getVolume() {
        return volume;
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof TradeOrder t && orderId.equals(t.orderId);
    }

    @Override
    public int hashCode() {
        return orderId.hashCode();
    }

    @Override
    public String toString() {
        return String.format("%s %s %.2f x %.4f", orderId, pair, price, volume);
    }
}

/** Завдання 39: герой RPG з унікальними бафами. */
abstract class RpgHero {
    private final String name;
    protected int hp;
    private final Set<String> activeBuffs = new HashSet<>();

    public RpgHero(String name, int hp) {
        this.name = name;
        this.hp = hp;
    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    /** Set гарантує, що той самий баф не накладається двічі. */
    public boolean applyBuff(String buff) {
        return activeBuffs.add(buff);
    }

    public int buffCount() {
        return activeBuffs.size();
    }
}

interface Poisonable {
    boolean isPoisoned();

    void tickPoison();
}

interface Regenerating {
    void healTurn();
}

class Warrior extends RpgHero {
    public Warrior(String name, int hp) {
        super(name, hp);
    }
}

class Mage extends RpgHero implements Poisonable {
    private final boolean poisoned;

    public Mage(String name, int hp, boolean poisoned) {
        super(name, hp);
        this.poisoned = poisoned;
    }

    @Override
    public boolean isPoisoned() {
        return poisoned;
    }

    @Override
    public void tickPoison() {
        hp -= 15;
    }
}

class Ranger extends RpgHero implements Poisonable, Regenerating {
    private final boolean poisoned;

    public Ranger(String name, int hp, boolean poisoned) {
        super(name, hp);
        this.poisoned = poisoned;
    }

    @Override
    public boolean isPoisoned() {
        return poisoned;
    }

    @Override
    public void tickPoison() {
        hp -= 15;
    }

    @Override
    public void healTurn() {
        hp += 8;
    }
}
