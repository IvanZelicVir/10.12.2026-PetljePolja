import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //   Napišite Java program koji na ekranu ispisuje pravokutnik sastavljen od zvjezdica (*) dimenzija 4 retka i 7 stupaca.


        Scanner sc = new Scanner(System.in);
        System.out.println("Unesi broj redaka");
        int redovi = sc.nextInt();
        System.out.println("Unesi broj stupaca");
        int stupci =sc.nextInt();


        //vanjska petlja koja ispisuje retke/kontrolira u kojem se retku nalazimo
        for (int i = 1; i <= redovi; i++){

            //unutarnja petlja koja ispisuje zvjezdice u retku
            for (int j = 1; j <= stupci; j++) {
                System.out.print("*");
            }
            System.out.println();

        }
        // DZ:  Napišite Java program koji na ekranu ispisuje pravokutnik sastavljen od zvjezdica (*) i ljestvi (#) dimenzija X retka i Y stupaca.
        /*
         *****
         #####
         *****
         #####
         * */

    }

}

