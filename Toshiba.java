public class Toshiba implements Laptop { // Class Toshiba mengimplementasikan interface Laptop

    private int volume = 40; // Menyimpan volume awal sebesar 40
    private boolean isPowerOn = false; // Status laptop, default mati

    @Override
    public void powerOn() { // Method untuk menyalakan laptop
        isPowerOn = true; // Mengubah status laptop menjadi menyala
        System.out.println("Toshiba hidup..."); // Menampilkan pesan laptop menyala
    }

    @Override
    public void powerOff() { // Method untuk mematikan laptop
        isPowerOn = false; // Mengubah status laptop menjadi mati
        System.out.println("Toshiba dimatikan..."); // Menampilkan pesan laptop mati
    }

    @Override
    public void volumeUp() { // Method untuk menaikkan volume
        if (isPowerOn) { // Mengecek apakah laptop sudah menyala
            volume += 2; // Menambah volume sebesar 2
            System.out.println("Volume Toshiba: " + volume); // Menampilkan volume terbaru
        } else {
            System.out.println("Laptop masih OFF!"); // Pesan jika laptop belum menyala
        }
    }

    @Override
    public void volumeDown() { // Method untuk menurunkan volume
        if (isPowerOn) { // Mengecek apakah laptop sudah menyala
            volume -= 2; // Mengurangi volume sebesar 2
            System.out.println("Volume Toshiba: " + volume); // Menampilkan volume terbaru
        } else {
            System.out.println("Laptop masih OFF!"); // Pesan jika laptop belum menyala
        }
    }
}