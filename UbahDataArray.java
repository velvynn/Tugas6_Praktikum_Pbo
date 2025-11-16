package tugasarray;

public class UbahDataArray {
    public static void run() {
        System.out.println("=== Ubah Data Array ===");

        String[] mobil = {"Tesla", "Suzuki", "Civic", "Mazda", "BMW"};

        for (int i = 0; i < mobil.length; i++) {
            if (mobil[i].equals("Suzuki")) {
                mobil[i] = "Toyota";
                System.out.println("Suzuki diganti menjadi: " + mobil[i]);
            }
        }

        System.out.println();
    }
}