package tugasarray;

import java.util.Scanner;

public class DataMahasiswa {

    public static void run() {
        System.out.println("=== Data Mahasiswa ===");
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah mahasiswa: ");
        int n = sc.nextInt();
        sc.nextLine();

        String[] nama = new String[n];
        int[] nilai = new int[n];
        String[] status = new String[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Nama: ");
            nama[i] = sc.nextLine();

            System.out.print("Nilai: ");
            nilai[i] = sc.nextInt();
            sc.nextLine();

            status[i] = nilai[i] < 50 ? "Tidak Lulus" : "Lulus";
        }

        System.out.println("\nDaftar Nilai Mahasiswa");
        System.out.println("No\tNama\t\tNilai\tStatus");
        for (int i = 0; i < n; i++) {
            System.out.println((i+1) + "\t" + nama[i] + "\t\t" + nilai[i] + "\t" + status[i]);
        }
        System.out.println();
    }
}