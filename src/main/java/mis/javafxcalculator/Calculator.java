package mis.javafxcalculator;

public class Calculator {
    private double a;
    private double b;

    public void setNumbers(double a, double b) {
        this.a = a;
        this.b = b;
    }

    public double add() {
        return a + b;
    }

    public double subtract() {
        return a - b;
    }

    public double multiply() {
        return a * b;
    }

    public double divide() {
        return a / b;
    }
}