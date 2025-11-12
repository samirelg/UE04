package h3;

public class H3_main {
    public static void main(String[] args) {
        float celsiusFloat = 14.2F;
        float fahrenheitFloat;

        double celsiusDouble = 14.2;
        double fahrenheitDouble;

        fahrenheitFloat = celsiusFloat*9F/5F+32F;
        fahrenheitDouble = celsiusDouble*(9.0/5.0)+32;


        System.out.println(fahrenheitFloat);
        System.out.println(fahrenheitDouble);
    } 
}
