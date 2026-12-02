package semester1.practice13.homework;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Домашня робота №13, Завдання 2 (3 бали): склад товарів.
 * Композиція (Warehouse HAS-A Product), дві HashMap, захисна копія, Iterator.
 */
public class Task2WarehouseInventory {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        Warehouse warehouse = new Warehouse();
        warehouse.addProduct(new Product("SKU-1", "Ноутбук Lenovo", 28000.0), 3);
        warehouse.addProduct(new Product("SKU-2", "Мишка Logitech", 1200.0), 5);
        warehouse.addProduct(new Product("SKU-3", "Клавіатура Keychron", 3500.0), 2);
        warehouse.addProduct(new Product("SKU-4", "Кабель USB-C", 250.0), 4);

        System.out.println("================ \uD83D\uDCE6 СКЛАД ТОВАРІВ (WAREHOUSE) ================");
        System.out.printf("Початкова вартість складу (%d позиції): %.2f грн%n",
                warehouse.getStockCopy().size(), warehouse.getTotalInventoryValue());

        System.out.println("\n--- Операції руху товарів ---");
        warehouse.restock("SKU-2", 3);
        System.out.println("  \u2795 Поповнення SKU-2 (+3 шт.) -> залишок: " + warehouse.getStockCopy().get("SKU-2"));
        sellAndReport(warehouse, "SKU-1", 1);
        sellAndReport(warehouse, "SKU-3", 2);
        sellAndReport(warehouse, "SKU-4", 10);
        sellAndReport(warehouse, "SKU-4", 4);

        System.out.println("\n--- Очищення нульових залишків через Iterator ---");
        List<String> empty = new ArrayList<>();
        for (Map.Entry<String, Integer> e : warehouse.getStockCopy().entrySet()) {
            if (e.getValue() == 0) {
                empty.add(e.getKey());
            }
        }
        Collections.sort(empty);
        int removed = warehouse.removeOutOfStock();
        System.out.println("  \uD83D\uDDD1\uFE0F Видалено позицій із залишком 0: " + removed + " (" + String.join(", ", empty) + ")");
        HashMap<String, Integer> stock = warehouse.getStockCopy();
        System.out.println("  \u2022 Активних позицій залишилось: " + stock.size());
        List<String> skus = new ArrayList<>(stock.keySet());
        Collections.sort(skus);
        for (String sku : skus) {
            Product p = warehouse.getProduct(sku);
            int qty = stock.get(sku);
            System.out.printf("  \u2022 %s (%s): %d шт. x %-8s = %.2f грн%n",
                    sku, p.getName(), qty, String.format("%.2f", p.getPrice()), p.getPrice() * qty);
        }
        System.out.printf("  \uD83D\uDCB0 Підсумкова вартість складу: %.2f грн%n", warehouse.getTotalInventoryValue());
        System.out.println("==============================================================");
    }

    private static void sellAndReport(Warehouse w, String sku, int qty) {
        int before = w.getStockCopy().getOrDefault(sku, 0);
        if (w.sell(sku, qty)) {
            System.out.println("  \u2705 Продаж " + sku + " (-" + qty + " шт.)     -> залишок: " + w.getStockCopy().get(sku));
        } else {
            System.out.println("  \u26A0\uFE0F Відхилено продаж " + sku + " (" + qty + " шт.) \u2014 на складі лише " + before + " шт.!");
        }
    }
}

/** Товар. */
class Product {
    private final String sku;
    private final String name;
    private final double price;

    public Product(String sku, String name, double price) {
        if (price <= 0) {
            throw new IllegalArgumentException("Ціна має бути додатною: " + price);
        }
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

/** Склад: catalog (sku -> Product) та stock (sku -> кількість). */
class Warehouse {
    private final HashMap<String, Product> catalog = new HashMap<>();
    private final HashMap<String, Integer> stock = new HashMap<>();

    public boolean addProduct(Product p, int initialQty) {
        if (p == null || initialQty < 0 || catalog.containsKey(p.getSku())) {
            return false;
        }
        catalog.put(p.getSku(), p);
        stock.put(p.getSku(), initialQty);
        return true;
    }

    public boolean restock(String sku, int amount) {
        if (!catalog.containsKey(sku) || amount <= 0) {
            return false;
        }
        stock.put(sku, stock.getOrDefault(sku, 0) + amount);
        return true;
    }

    public boolean sell(String sku, int qty) {
        int have = stock.getOrDefault(sku, 0);
        if (qty <= 0 || have < qty) {
            return false;
        }
        stock.put(sku, have - qty);
        return true;
    }

    /** Через Iterator видаляє позиції із залишком 0 (і з stock, і з catalog). */
    public int removeOutOfStock() {
        int removed = 0;
        Iterator<Map.Entry<String, Integer>> it = stock.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Integer> e = it.next();
            if (e.getValue() == 0) {
                catalog.remove(e.getKey());
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    public double getTotalInventoryValue() {
        double total = 0;
        for (Map.Entry<String, Integer> e : stock.entrySet()) {
            total += catalog.get(e.getKey()).getPrice() * e.getValue();
        }
        return total;
    }

    public Product getProduct(String sku) {
        return catalog.get(sku);
    }

    public HashMap<String, Integer> getStockCopy() {
        return new HashMap<>(stock);
    }
}
