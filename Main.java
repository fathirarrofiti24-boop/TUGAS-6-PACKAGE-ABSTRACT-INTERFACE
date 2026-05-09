import java.util.Scanner; // Import Scanner untuk input dari keyboard

public class Main { // Class utama program
    public static void main(String[] args) { // Method utama yang pertama dijalankan

        try (Scanner input = new Scanner(System.in)) { // Membuat objek Scanner dan auto close

            System.out.println("Pilih Laptop:"); // Menampilkan pilihan laptop
            System.out.println("1. Lenovo");
            System.out.println("2. Toshiba");
            System.out.println("3. MacBook");
            System.out.print("Masukkan pilihan: ");

            // Mengecek apakah input angka, jika tidak default ke 1
            int pilih = input.hasNextInt() ? input.nextInt() : 1;
            input.nextLine(); // Membersihkan buffer setelah input angka

            Laptop laptop; // Membuat variabel bertipe interface Laptop

            switch (pilih) { // Menentukan objek laptop berdasarkan pilihan user
                case 1 -> laptop = new Lenovo(); // Jika pilih 1, buat objek Lenovo
                case 2 -> laptop = new Toshiba(); // Jika pilih 2, buat objek Toshiba
                case 3 -> laptop = new Macbook(); // Jika pilih 3, buat objek Macbook
                default -> { // Jika input tidak valid
                    System.out.println("Pilihan tidak valid, pakai Lenovo");
                    laptop = new Lenovo(); // Default memakai Lenovo
                }
            }

            String perintah; // Variabel untuk menyimpan command user

            do {
                System.out.println("\n=== MENU ==="); // Menampilkan menu command
                System.out.println("ON | OFF | UP | DOWN | EXIT");
                System.out.print("Input: ");

                perintah = input.nextLine().toUpperCase(); 
                // Mengambil input lalu mengubah ke huruf besar

                switch (perintah) { // Mengecek command yang dimasukkan
                    case "ON" -> laptop.powerOn(); // Menyalakan laptop
                    case "OFF" -> laptop.powerOff(); // Mematikan laptop
                    case "UP" -> laptop.volumeUp(); // Menambah volume
                    case "DOWN" -> laptop.volumeDown(); // Mengurangi volume
                    case "EXIT" -> System.out.println("Program selesai..."); // Keluar program
                    default -> System.out.println("Perintah tidak dikenal!"); 
                    // Jika command salah
                }

            } while (!perintah.equals("EXIT")); 
            // Perulangan berjalan selama command bukan EXIT
        }
    }
}