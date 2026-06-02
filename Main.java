package tugas_pbo;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Laptop laptopPilihan = null;

        System.out.println("=== PILIH LAPTOP ===");
        System.out.println("1. Toshiba");
        System.out.println("2. MacBook");
        System.out.print("Masukkan pilihan (1/2): ");
        int pilihan = input.nextInt();
        input.nextLine(); // Membersihkan buffer string

        if (pilihan == 1) {
            laptopPilihan = new Toshiba();
        } else if (pilihan == 2) {
            laptopPilihan = new MacBook();
        } else {
            System.out.println("Pilihan tidak valid. Program keluar.");
            return;
        }

        // Membuat objek user
        LaptopUser user = new LaptopUser(laptopPilihan);
        String aksi;

        System.out.println("\n=== KONTROL LAPTOP ===");
        System.out.println("Ketik 'ON'   : Menyala");
        System.out.println("Ketik 'OFF'  : Mematikan");
        System.out.println("Ketik 'UP'   : Menambah Volume");
        System.out.println("Ketik 'DOWN' : Mengurangi Volume");
        System.out.println("Ketik 'EXIT' : Keluar Aplikasi");
        System.out.println("-----------------------");

        while (true) {
            System.out.print("Masukkan Perintah: ");
            aksi = input.nextLine().toUpperCase(); // Mengubah input ke huruf besar semua

            if (aksi.equals("EXIT")) {
                System.out.println("Program selesai. Terima kasih!");
                break;
            }

            switch (aksi) {
                case "ON":
                    user.turnOnLaptop();
                    break;
                case "OFF":
                    user.turnOffLaptop();
                    break;
                case "UP":
                    user.makeLaptopLouder();
                    break;
                case "DOWN":
                    user.makeLaptopSilent();
                    break;
                default:
                    System.out.println("Perintah salah! Gunakan (ON, OFF, UP, DOWN, atau EXIT).");
                    break;
            }
        }
        input.close();
    }
}