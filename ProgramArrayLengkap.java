package tugasarray;

import java.util.Arrays;
import java.util.Scanner;

public class ProgramArrayLengkap {

    public static void run() {
        System.out.println("=== Program Array Lengkap ===");
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah elemen array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        // input semua elemen
        for (int i = 0; i < n; i++) {
            System.out.print("Elemen ke-" + i + ": ");
            arr[i] = sc.nextInt();
        }

        // cari terbesar dan terkecil
        int max = arr[0], min = arr[0];
        int idxMax = 0, idxMin = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] > max) { max = arr[i]; idxMax = i; }
            if (arr[i] < min) { min = arr[i]; idxMin = i; }
        }

        System.out.println("Nilai terbesar: " + max + " pada index " + idxMax);
        System.out.println("Nilai terkecil: " + min + " pada index " + idxMin);

        // jumlah dan rata-rata
        int total = 0;
        for (int x : arr) total += x;

        double rata = total / (double)n;
        System.out.println("Jumlah total: " + total);
        System.out.println("Rata-rata: " + rata);

        // elemen ganjil
        System.out.print("Elemen berindeks ganjil: ");
        for (int i = 1; i < n; i += 2) System.out.print(arr[i] + " ");
        System.out.println();

        // elemen genap
        System.out.print("Elemen berindeks genap: ");
        for (int i = 0; i < n; i += 2) System.out.print(arr[i] + " ");
        System.out.println();

        // sorting
        Arrays.sort(arr);
        System.out.println("Array urut: " + Arrays.toString(arr));

        System.out.println();
    }
}