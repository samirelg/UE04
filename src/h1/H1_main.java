package h1;

public class H1_main {
    public static void main(String[] args) {
    int zone = 6;
    double price = 2;

    switch (zone) {
        case 6:
            price = 1;
            break;

        case 5:
            price = price + 0.70;

        case 4: 
        case 3:
            price = price + 0.50;

        case 2:
            price = price + 0.35;

        case 1:
            price = price + 0.00;
            break;

        default:
            System.out.println("Diese Zone existiert nicht.");
            break;
    }
    System.out.printf("%.2f€\n", price);

    }

}
