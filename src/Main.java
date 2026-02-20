//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.function.BiFunction;

public class Main {

    public static void main(String[] args) {

        BiFunction<Integer, Integer, Integer> addition =
                (a, b) -> a + b;

        BiFunction<Integer, Integer, Integer> subtraction =
                (a, b) -> a - b;

        BiFunction<Integer, Integer, Integer> multiplication =
                (a, b) -> a * b;

        BiFunction<Integer, Integer, Integer> division = (a, b) -> {
            if (b == 0) {
                System.out.println("Error: Division by zero is not allowed.");
                return 0;
            }
            return a / b;
        };


        int num1 = 10;
        int num2 = 5;

        System.out.println("Addition: " + num1 + " + " + num2 + " = " +
                FunctionalCalculator.calculate(num1, num2, addition));

        System.out.println("Subtraction: " + num1 + " - " + num2 + " = " +
                FunctionalCalculator.calculate(num1, num2, subtraction));

        System.out.println("Multiplication: " + num1 + " * " + num2 + " = " +
                FunctionalCalculator.calculate(num1, num2, multiplication));

        System.out.println("Division: " + num1 + " / " + num2 + " = " +
                FunctionalCalculator.calculate(num1, num2, division));
    }
}