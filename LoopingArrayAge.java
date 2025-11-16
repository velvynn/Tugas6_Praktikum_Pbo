package tugasarray;

public class LoopingArrayAge {

    public static void run() {
        System.out.println("=== Looping Array Age ===");

        int[] age = {12, 4, 5, 2, 6};

        System.out.println("Loop for biasa:");
        for (int i = 0; i < age.length; i++)
            System.out.print(age[i] + " ");

        System.out.println("\nLoop for-each:");
        for (int x : age)
            System.out.print(x + " ");

        System.out.println("\n");
    }
}