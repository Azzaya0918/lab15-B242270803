package lab;

/**
 * Энгийн тооцооллын класс.
 */
public class Calculator {

    /** Хоёр тоог нэмэх */
    public int add(int a, int b) {
        return a + b;
    }

    /** Хоёр тоог хасах */
    public int subtract(int a, int b) {
        return a - b;
    }

    /** Хоёр тоог үржүүлэх */
    public int multiply(int a, int b) {
        return a * b;
    }

    /**
     * Хоёр тоог хуваах.
     *
     * @throws ArithmeticException тэгд хуваахад
     */
    public double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Тэгд хуваах боломжгүй");
        }
        return a / b;
    }
}
