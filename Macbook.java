public class Macbook implements Laptop { // Class Macbook mengimplementasikan interface Laptop

    private int volume = 60; // Menyimpan volume awal sebesar 60
    private boolean isPowerOn = false; // Status laptop, default mati

    @Override
    public void powerOn() { // Method untuk menyalakan laptop
        isPowerOn = true; // Mengubah status laptop menjadi menyala
        System.out.println("MacBook menyala..."); // Menampilkan pesan laptop menyala
    }

    @Override
    public void powerOff() { // Method untuk mematikan laptop
        isPowerOn = false; // Mengubah status laptop menjadi mati
        System.out.println("MacBook mati..."); // Menampilkan pesan laptop mati
    }

    @Override
    public void volumeUp() { // Method untuk menaikkan volume
        if (isPowerOn) { // Mengecek apakah laptop sudah menyala
            volume += 5; // Menambah volume sebesar 5
            System.out.println("Volume MacBook: " + volume); // Menampilkan volume terbaru
        } else {
            System.out.println("MacBook belum ON!"); // Pesan jika laptop belum menyala
        }
    }

    @Override
    public void volumeDown() { // Method untuk menurunkan volume
        if (isPowerOn) { // Mengecek apakah laptop sudah menyala
            volume -= 5; // Mengurangi volume sebesar 5
            System.out.println("Volume MacBook: " + volume); // Menampilkan volume terbaru
        } else {
            System.out.println("MacBook belum ON!"); // Pesan jika laptop belum menyala
        }
    }
}