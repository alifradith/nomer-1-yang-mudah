import java.util.Scanner;

public class mudah1
 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input berat paket (dalam kg)
        System.out.print("Masukkan berat paket (kg): ");
        double berat = scanner.nextDouble();

        // Input jarak tempuh (dalam km)
        System.out.print("Masukkan jarak tempuh (km): ");
        double jarak = scanner.nextDouble();

        // Input dimensi paket (dalam cm)
        System.out.print("Masukkan panjang paket (cm): ");
        double panjang = scanner.nextDouble();
        System.out.print("Masukkan lebar paket (cm): ");
        double lebar = scanner.nextDouble();
        System.out.print("Masukkan tinggi paket (cm): ");
        double tinggi = scanner.nextDouble();

        // Hitung volume paket
        double volume = panjang * lebar * tinggi;

        // Hitung biaya berdasarkan berat dan jarak
        double biayaBerat;
        if (jarak <= 10) {
            biayaBerat = berat * 4250;
        } else {
            biayaBerat = berat * 6000;
        }

        // Hitung biaya volume
        double biayaVolume = 0;
        if (volume > 100) {
            biayaVolume = 50000;
        }

        // Hitung total biaya
        double totalBiaya = biayaBerat + biayaVolume;

        // Output hasil
        System.out.println("Volume paket: " + volume + " cm³");
        System.out.println("Biaya pengiriman berdasarkan berat: Rp " + biayaBerat);
        System.out.println("Biaya tambahan volume: Rp " + biayaVolume);
        System.out.println("Total biaya pengiriman: Rp " + totalBiaya);

        scanner.close();
    }
}
