package tugasarray;

class MyThread extends Thread {
    public void run() {
        System.out.println("Thread baru sedang berjalan...");
    }
}

public class ThreadBaru {

    public static void run() {
        System.out.println("=== Thread Baru ===");

        MyThread t = new MyThread();
        t.start();

        System.out.println();
    }
}