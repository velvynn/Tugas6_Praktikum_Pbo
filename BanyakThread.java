package tugasarray;

import java.util.Scanner;

class WorkerThread extends Thread {
    @Override
    public void run() {
        System.out.println("Thread berjalan: " + this.getName());
    }
}

public class BanyakThread {

    public static void run() {
        System.out.println("=== Banyak Thread ===");
        Scanner sc = new Scanner(System.in);

        System.out.print("Berapa banyak thread yang ingin dibuat? ");
        int jumlah = sc.nextInt();

        for (int i = 0; i < jumlah; i++) {
            WorkerThread t = new WorkerThread();
            t.start();
        }

        System.out.println();
    }
}