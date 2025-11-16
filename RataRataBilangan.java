package tugasarray;

import java.util.Scanner;

public class RataRataBilangan {

    public static void run() {
        System.out.println("=== Rata-rata Bilangan ===");
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah bilangan: ");
        int n = sc.nextInt();

        int[] angka = new int[n];

        for (int i = 0; i < n; i++) {
            try {
                System.out.print("Bilangan ke-" + (i+1) + ": ");
                angka[i] = sc.nextInt();
            } catch (Exception e) {
                System.out.println("Error: input bukan angka!");
                sc.nextLine();
                i--;
            }
        }

        int total = 0;
        for (int x : angka) total += x;

        double rata = total / (double)n;

        System.out.println("Rata-rata = " + rata);
        System.out.println();
    }
}