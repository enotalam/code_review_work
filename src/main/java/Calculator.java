public class Calculator {

    /** Возвращает сумму a и b. */
    public int add(int a, int b) {
        return a + b;
    }

    /** Возвращает разность a и b (a - b). */
    public int dif(int a, int b) {
        return a - b;
    }

    /** Возвращает целую часть от деления a на b. Деление на ноль запрещено. */
    public int div(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Деление на ноль");
        }
        return a / b;
    }

    /** Возвращает произведение a и b. */
    public int times(int a, int b) {
        return a * b;
    }

    /** Вычисляет значение выражения (a - b) * c + d / e, используя методы выше. */
    public int solver() {
        int a = 10, b = 4, c = 5, d = 30, e = 6;
        return add(times(dif(a, b), c), div(d, e));
    }
}