package h2;

public class H2_main {
    public static void main(String[] args) {
    boolean x;
    boolean y;

    boolean a;
    boolean b;
    boolean c;

    int input = 10;
    
    x = (input == 10 || input == 11);
    y = (input == 1 || input == 11);

    boolean E1 = x;
    boolean E2 = y;
    boolean E3 = x != y;
    
    a = (E1 && E2);
    b = (E1 || E3);
    c = ((x && !y) || (!x && !y));

    System.out.println("x=" + x + ", y=" + y + ", a=" + a + ", b=" + b + ", c=" + c);
    }
}
