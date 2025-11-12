package p1;

public class P1_main {
    public static void main(String[] args) {
        int stockwerk = 1;
        String ausgabe;

        switch(stockwerk) {
            case -1:
                ausgabe = "Parkhaus";
                break;

            case 0:
                ausgabe = "Angebote";
                break;

            case 1:
                ausgabe = "Damenbekleidung";
                break;

            case 2:
                ausgabe = "Herrenbekleidung";
                break;

            case 3:
                ausgabe = "Kinderbekleidung";
                break;

            default:
                ausgabe = "Unbekannt";
                break;    
        }
        System.out.println(ausgabe);

    }

}
