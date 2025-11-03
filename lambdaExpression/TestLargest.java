package lambdaExpression;


public class TestLargest {
    public static void main(String[] args) {
        LargestNumber obj = (int num1, int num2, int num3) -> {
            if (num1 > num2 && num1 > num3) {
                System.out.println(num1 + " is largest number!!");
            } else if (num2 > num1 && num2 > num3) {
                System.out.println(num2 + " is largest number");
            } else {
                System.out.println(num3 + " is largest number");
            }
        };

        // Example usage
        obj.findLargest(12, 45, 33);
    }
}