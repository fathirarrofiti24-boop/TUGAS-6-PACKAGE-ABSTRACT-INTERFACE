public class Lenovo implements Laptop { // Class Lenovo mengimplementasikan interface Laptop

    private int volume = 50; // Menyimpan volume awal sebesar 50
    private boolean isPowerOn = false; // Status laptop, default mati

    @Override
    public void powerOn() { // Method untuk menyalakan laptop
        isPowerOn = true; // Mengubah status laptop menjadi menyala
        System.out.println("Lenovo menyala..."); // Menampilkan pesan laptop menyala
    }

    @Override
    public void powerOff() { // Method untuk mematikan laptop
        isPowerOn = false; // Mengubah status laptop menjadi mati
        System.out.println("Lenovo mati..."); // Menampilkan pesan laptop mati
    }

    @Override
    public void volumeUp() { // Method untuk menaikkan volume
        if (isPowerOn) { // Mengecek apakah laptop sudah menyala
            volume++; // Menambah volume 1 tingkat
            System.out.println("Volume Lenovo: " + volume); // Menampilkan volume terbaru
        } else {
            System.out.println("Nyalakan dulu laptop!"); // Pesan jika laptop belum menyala
        }
    }

    @Override
    public void volumeDown() { // Method untuk menurunkan volume
        if (isPowerOn) { // Mengecek apakah laptop sudah menyala
            volume--; // Mengurangi volume 1 tingkat
            System.out.println("Volume Lenovo: " + volume); // Menampilkan volume terbaru
        } else {
            System.out.println("Nyalakan dulu laptop!"); // Pesan jika laptop belum menyala
        }
    }
}