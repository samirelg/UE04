package p12;

public class P12_main {
    public static void main(String[] args) {
        int stockwerk = -1;
        String ausgabe;

        switch(stockwerk) {
            case -1:
                ausgabe = "Parkhaus";
                System.out.println(ausgabe);
                break;
                

            case 3:
                ausgabe = "Kinderbekleidung";
                System.out.println(ausgabe);

            case 2:
                ausgabe = "Herrenbekleidung";
                System.out.println(ausgabe);

            case 1:
                ausgabe = "Damenbekleidung";
                System.out.println(ausgabe);


            case 0:
                ausgabe = "Angebote";
                System.out.println(ausgabe);
                break;


            default:
                ausgabe = "Unbekannt";
                System.out.println(ausgabe);
                break;    
        }

    }

}
