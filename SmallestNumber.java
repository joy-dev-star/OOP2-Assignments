public class SmallestNumber {
    
    public static int smallest(int num1, int num2, int num3) {
        int smallest = num1;
        
        if (num2 < smallest) {
            smallest = num2;
        }
        if (num3 < smallest) {
            smallest = num3;
        }
        
        return smallest;
    }

    public static void main(String[] args) {
        int num1 = 25;
        int num2 = 37;
        int num3 = 29;

        int result = smallest(num1, num2, num3);
        System.out.println("The smallest value is " + result);
    }
}
        
    