public class JavaPolja {
    public static void JavaPolja(String[] args) {

        int[] brojevi = new int[5];
        brojevi[0] = 11;
        brojevi[2] = 43;
        brojevi[1] = 22;
//        brojevi[4] = 66;
        brojevi[3] = 55;

//        brojevi[5] = 77;

        System.out.println("***Ispis sadržaja kolekcije/polja*****");
        for (int i : brojevi) {
            System.out.println(i);
        }

        //primjeri polja
        int[] poljeCijelihBrojeva = new int[] { 2, 4, 6, 8, 10 };
        int[] poljeCijelihBrojeva1 = { 2, 4, 6, 8, 10 };

        System.out.println("***Ispis pojedinih indexa polja*****");
        System.out.println("Index 3.: " + poljeCijelihBrojeva[3]);
        System.out.println("Index 6.: " + poljeCijelihBrojeva[6]);

        System.out.println("***Ispis veličine*****");
        System.out.println("Veličina polja je: " + poljeCijelihBrojeva1.length);


    }
}

