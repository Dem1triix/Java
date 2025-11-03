package lambdaExpression;

public class Test {
    public static void main(String[] args) {
        // Using anonymous inner class
        Square s = new Square() {
            @Override
            public int calSquare(int num) {
                return num * num;
            }
        };
        System.out.println("Square is: " + s.calSquare(8));

        // Using Lambda Expression
        Square sq = (int num) -> {
            return num * num;
        };
        System.out.println("Square is: " + sq.calSquare(5));
    }
}