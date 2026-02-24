public class AverageCalculator {

    public static double computeAverage(int num1, int num2, int num3) {
        return (num1 + num2 + num3) / 3.0; 
    }

    public static void main(String[] args) {
        int first = 25;
        int second = 45;
        int third = 65;

        double average = computeAverage(first, second, third);
        System.out.println("The average value is " + average);
    }
}