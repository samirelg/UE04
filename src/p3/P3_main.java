package p3;

public class P3_main {
    public static void main(String[] args) {
        boolean[] xWerte = {true, true, false, false};
        boolean[] yWerte = {true, false, true, false};

        System.out.printf("| %-5s | %-5s | %-5s | %-5s | %-5s | %-5s |\n", "X", "Y", "A", "B", "C", "D");
        System.out.println("|-------|-------|-------|-------|-------|-------|");

        for (int i = 0; i < xWerte.length; i++) {
            boolean x = xWerte[i];
            boolean y = yWerte[i];

            boolean resultA = !(x!=y && x==y);
            boolean resultB = x || true;
            boolean resultC = x && false;
            boolean resultD = (x&&!y)||(!x);

            System.out.printf("| %-5s | %-5s | %-5s | %-5s | %-5s | %-5s |\n", x, y, resultA, resultB, resultC, resultD);
        }

        
    }

}
