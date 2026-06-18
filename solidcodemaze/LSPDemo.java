import java.util.Arrays;

abstract class Calculator {
    protected int[] numbers;

    public Calculator(int[] numbers) {
        this.numbers = numbers;
    }

    public abstract int calculate();
}
class SumCalculator extends Calculator {
    public SumCalculator(int[] numbers) {
        super(numbers);
    }

    public int calculate() {
        return Arrays.stream(numbers).sum();
    }
}

class EvenNumbersSumCalculator extends  Calculator {

    public EvenNumbersSumCalculator(int[] numbers) {
        super(numbers);
    }

    @Override
    public int calculate() {
        return Arrays.stream(numbers)
                     .filter(x -> x % 2 == 0)
                     .sum();
    }
}

public class LSPDemo {
    public static void main(String[] args) {

        int[] numbers = {5, 7, 9, 8, 1, 6, 4};

        Calculator sum = new SumCalculator(numbers);
        System.out.println("The sum of all the numbers: " + sum.calculate());

        System.out.println();

        Calculator evenSum = new EvenNumbersSumCalculator(numbers);
        System.out.println("The sum of all the even numbers: " + evenSum.calculate());
    }
}