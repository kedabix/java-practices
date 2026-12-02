package semester1.practice12.homework;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;

/**
 * Домашня робота №12, Завдання 2 (3 бали): платіжний фільтр банку.
 * Поліморфні платежі (ArrayList), чорний список (HashSet), очищення через Iterator.
 */
public class Task2PaymentFilterAndAudit {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        HashSet<String> blocked = new LinkedHashSet<>(List.of("ScamShop", "FakeStore"));
        PaymentProcessor processor = new PaymentProcessor(blocked, 20000.0);

        processor.addPayment(new CardPayment("P-01", "Rozetka", 4000.0));
        processor.addPayment(new TransferPayment("P-02", "Comfy", 10000.0));
        processor.addPayment(new CardPayment("P-01", "Rozetka", 4000.0));   // повторно надісланий дублікат
        processor.addPayment(new CardPayment("P-03", "ScamShop", 5000.0));   // магазин із чорного списку
        processor.addPayment(new TransferPayment("P-04", "LuxWatch", 25000.0)); // понад ліміт
        processor.addPayment(new CardPayment("P-05", "Rozetka", 2000.0));
        processor.addPayment(new TransferPayment("P-06", "Allo", 5000.0));

        HashSet<String> blockedView = processor.getBlockedShopsCopy();
        System.out.println("================ \uD83D\uDEE1\uFE0F БАНКІВСЬКИЙ ПЛАТІЖНИЙ ФІЛЬТР \uD83D\uDEE1\uFE0F ================");
        System.out.println("Чорний список магазинів [" + blockedView.size() + "]: " + blockedView);
        System.out.printf("Ліміт одного платежу: %.2f грн | Вхідних платежів: %d%n",
                processor.getMaxLimit(), processor.getPaymentsCopy().size());

        System.out.println("\n--- Очищення черги через Iterator.remove() ---");
        int removed = processor.cleanPayments();

        List<Payment> approved = processor.getPaymentsCopy();
        System.out.println("\n--- Схвалені платежі (залишилось " + approved.size() + ") ---");
        for (Payment p : approved) {
            System.out.printf("  \u2705 %s | %-7s | Сума: %8.2f | Комісія: %6.2f | Нетто: %8.2f грн%n",
                    p.getId(), p.getShopName(), p.getAmount(), p.calculateFee(), p.getNetAmount());
        }

        double gross = processor.getTotalGross();
        double fees = processor.getTotalFees();
        System.out.println("\n--- Фінансовий підсумок ---");
        System.out.println("Видалено платежів: " + removed + " | Схвалено: " + approved.size());
        System.out.printf("Загальна сума (брутто): %.2f грн%n", gross);
        System.out.printf("Загальна комісія:       %.2f грн%n", fees);
        System.out.printf("Чиста сума (нетто):     %.2f грн%n", gross - fees);
        HashSet<String> shops = processor.getApprovedShops();
        System.out.println("Унікальні магазини [" + shops.size() + "]: " + shops);
        System.out.println("====================================================================");
    }
}

/** Абстрактний платіж; рівність визначається лише полем id. */
abstract class Payment {
    private final String id;
    private final String shopName;
    private final double amount;

    public Payment(String id, String shopName, double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сума платежу має бути додатною: " + amount);
        }
        this.id = id;
        this.shopName = shopName;
        this.amount = amount;
    }

    public String getId() {
        return id;
    }

    public String getShopName() {
        return shopName;
    }

    public double getAmount() {
        return amount;
    }

    public abstract double calculateFee();

    public double getNetAmount() {
        return amount - calculateFee();
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Payment p && id.equals(p.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}

/** Оплата карткою: комісія 1.5%. */
class CardPayment extends Payment {
    public CardPayment(String id, String shopName, double amount) {
        super(id, shopName, amount);
    }

    @Override
    public double calculateFee() {
        return getAmount() * 0.015;
    }
}

/** Банківський переказ: комісія 2% + 20 грн. */
class TransferPayment extends Payment {
    public TransferPayment(String id, String shopName, double amount) {
        super(id, shopName, amount);
    }

    @Override
    public double calculateFee() {
        return getAmount() * 0.02 + 20.0;
    }
}

/** Обробник платежів: композиція, інкапсуляція, захисні копії. */
class PaymentProcessor {
    private final ArrayList<Payment> payments = new ArrayList<>();
    private final HashSet<String> blockedShops;
    private final double maxLimit;

    public PaymentProcessor(HashSet<String> blockedShops, double maxLimit) {
        // захисна копія: зовнішня зміна переданої множини не вплине на обробник
        this.blockedShops = new LinkedHashSet<>(blockedShops);
        this.maxLimit = maxLimit;
    }

    public void addPayment(Payment p) {
        if (p != null) {
            payments.add(p);
        }
    }

    public HashSet<String> getBlockedShopsCopy() {
        return new LinkedHashSet<>(blockedShops);
    }

    public ArrayList<Payment> getPaymentsCopy() {
        return new ArrayList<>(payments);
    }

    public double getMaxLimit() {
        return maxLimit;
    }

    /** Один прохід Iterator: дублікати, чорний список, перевищення ліміту. Повертає кількість видалених. */
    public int cleanPayments() {
        HashSet<String> seenIds = new HashSet<>();
        int removed = 0;
        Iterator<Payment> it = payments.iterator();
        while (it.hasNext()) {
            Payment p = it.next();
            if (!seenIds.add(p.getId())) {
                System.out.printf("  \u274C [ДУБЛІКАТ]      %s | %s (%.2f грн) \u2014 видалено!%n",
                        p.getId(), p.getShopName(), p.getAmount());
                it.remove();
                removed++;
            } else if (blockedShops.contains(p.getShopName())) {
                System.out.printf("  \u274C [ЧОРНИЙ СПИСОК] %s | %s (%.2f грн) \u2014 видалено!%n",
                        p.getId(), p.getShopName(), p.getAmount());
                it.remove();
                removed++;
            } else if (p.getAmount() > maxLimit) {
                System.out.printf("  \u274C [ПОНАД ЛІМІТ]   %s | %s (%.2f грн) \u2014 видалено!%n",
                        p.getId(), p.getShopName(), p.getAmount());
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    public double getTotalGross() {
        double sum = 0;
        for (Payment p : payments) {
            sum += p.getAmount();
        }
        return sum;
    }

    public double getTotalFees() {
        double sum = 0;
        for (Payment p : payments) {
            sum += p.calculateFee();
        }
        return sum;
    }

    public HashSet<String> getApprovedShops() {
        HashSet<String> shops = new LinkedHashSet<>();
        for (Payment p : payments) {
            shops.add(p.getShopName());
        }
        return shops;
    }
}
