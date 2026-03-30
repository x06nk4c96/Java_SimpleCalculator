public class Calculator {
    public Result calculate(double num1, double num2, String op) {

        switch (op) {
            case "+":
                return new Result(add(num1, num2), true, "");

            case "-":
                return new Result(subtract(num1, num2), true, "");

            case "*":
                return new Result(multiply(num1, num2), true, "");
            
            case "/":
                try {
                    return new Result(divide(num1, num2), true, "");
                } catch (IllegalArgumentException e) {
                    return new Result(0, false, e.getMessage());
                }

            default:
                return new Result(0, false, "無效的運算符!");
        }
    }

    //每個運算的方法
    private double add(double a, double b) {
        return a + b;
    }

    private double subtract(double a, double b) {
        return a - b;
    }

    private double multiply(double a, double b) {
        return a * b;
    }

    private double divide(double a, double b) {
        if (b == 0) {
            throw new IllegalArgumentException("除數不能為零!");
        }
        return a / b;
    }
}
