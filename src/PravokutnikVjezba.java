import java.util.Scanner;

public class PravokutnikVjezba {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Unesi visina pravokutnika:");
        int visina = sc.nextInt();
        System.out.println("Unesi sirina pravokutnika:");
        int sirina = sc.nextInt();


        for (int i = 1; i <= visina; i++) {

            String znak;
            if (i % 2 == 1 ){
                znak = "☺";
            } else {
                znak = "☻";

          }

            for (int j = 1; j <= sirina; j++) {
                System.out.print(znak);
            }


            System.out.println();

        }
    }
}

