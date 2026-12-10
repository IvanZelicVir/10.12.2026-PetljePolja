import java.util.Scanner;

public class Vjezba {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Upiši broj: ");
        int broj = sc.nextInt();

        int ostatak = broj;
        int suma = 0;

        while (ostatak > 0) {
            int znamenka = ostatak % 10;
            suma += znamenka * znamenka * znamenka;
            ostatak = ostatak / 10;
        }

        if (suma == broj) {
            System.out.println(broj + " je Armstrongov broj.");
        } else {
            System.out.println(broj + " nije Armstrongov broj.");
        }

    }
}

/* Krivo sam napravio zadatak ali sam prvi put dobro napravio samo sam zamislio da moram

upisati broj i da mi on kaze jel i ili nije dobar */

