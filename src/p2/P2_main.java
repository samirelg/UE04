package p2;

public class P2_main {
    public static void main(String[] args) {
        int a = 3;
        int b = 5;
        int c = 6;
        double x = 1.5;
        double y = 2.3;

        int intResult;
        double doubleResult;

        intResult = c - a*3;
            System.out.println(intResult);

        intResult = c / b;
            System.out.println(intResult);

        intResult = a + b / c;
            System.out.println(intResult);

        doubleResult = (double)c/b;
            System.out.println(doubleResult);

        doubleResult = c + (double)a/b;
            System.out.println(doubleResult);

        doubleResult = x + (double)y*b;
            System.out.println(doubleResult);
    }

}
