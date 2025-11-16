package tugasarray;

import java.util.Scanner;

public class PenjumlahanMatriks {

    public static void run() {
        System.out.println("=== Penjumlahan Matriks ===");
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah baris: ");
        int baris = sc.nextInt();

        System.out.print("Masukkan jumlah kolom: ");
        int kolom = sc.nextInt();

        int[][] matriks = new int[baris][kolom];

        // input
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.print("Matriks[" + i + "][" + j + "] = ");
                matriks[i][j] = sc.nextInt();
            }
        }

        // jumlahkan semua elemen
        int total = 0;
        for (int[] row : matriks)
            for (int val : row)
                total += val;

        System.out.println("Jumlah seluruh elemen matriks = " + total);
        System.out.println();
    }
}