import java.util.Scanner;

public class MedianCalculator {

    public static void sortNumbers(int[] values) {
        for (int i = 0; i < values.length - 1; i++) {
            for (int j = 0; j < values.length - i - 1; j++) {
                if (values[j] > values[j + 1]) {
                    int temp = values[j];
                    values[j] = values[j + 1];
                    values[j + 1] = temp;
                }
            }
        }
    }

    public static int calculateMedian(int[] values) {
        sortNumbers(values);
        return values[values.length / 2];
    }

    public static void main(String[] args) {
        Scanner inputReader = new Scanner(System.in);

        int size = inputReader.nextInt();
        int[] values = new int[size];

        for (int i = 0; i < size; i++) {
            values[i] = inputReader.nextInt();
        }

        System.out.println(calculateMedian(values));
    }
}