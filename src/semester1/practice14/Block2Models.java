package semester1.practice14;

import java.util.Objects;

// =====================================================================
// БЛОК 2 (Завдання 9–16): допоміжні типи для EnumMap та пастки ключів
// =====================================================================

/** Завдання 9: статуси замовлення, порядок оголошення = порядок у EnumMap. */
enum OrderStatus {
    NEW, PROCESSING, SHIPPED, DELIVERED, CANCELLED
}

/** Завдання 16: ЗМІННИЙ ключ, поле code бере участь у equals/hashCode. */
class MutableKey {
    private String code;

    public MutableKey(String code) {
        this.code = code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof MutableKey other && Objects.equals(code, other.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code);
    }

    @Override
    public String toString() {
        return "MutableKey(" + code + ")";
    }
}

/** Завдання 16: правильне рішення, record незмінний, equals/hashCode генеруються за полями. */
record ImmutableKey(String code) {
}
