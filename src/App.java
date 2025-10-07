public class App {
    public static void main(String[] args) {
        // Membuat array karakter
        // Topik: Array of Object
        // Array ini berisi objek-objek dari kelas turunan (Warrior, Archer, Mage) yang semuanya merupakan subclass dari kelas abstrak Karakter.
        // Dengan menggunakan array ini, kita dapat mengelola berbagai jenis objek dalam satu struktur data.
        Karakter[] daftarKarakter = {
            new Warrior("Ardan", 200, 50, "Pedang Besar"), // Objek dari subclass Warrior
            new Archer("Lira", 150, 35, 5),               // Objek dari subclass Archer
            new Mage("Eldon", 120, 40, 50)                // Objek dari subclass Mage
        };

        System.out.println("=== INFORMASI KARAKTER ===");
        // Topik: Polymorphism
        // Polymorphism memungkinkan kita untuk memanggil metode yang sama (infoKarakter) pada objek-objek dari kelas yang berbeda.
        // Setiap objek akan menjalankan implementasi metode infoKarakter() sesuai dengan kelasnya masing-masing.
        for (Karakter k : daftarKarakter) {
            k.infoKarakter(); // Memanggil metode infoKarakter() yang di-override di masing-masing subclass
            System.out.println("--------------------------");
        }

        System.out.println("\n=== SIMULASI SERANGAN ===");
        // Topik: Polymorphism
        // Sama seperti sebelumnya, metode serang() dipanggil pada objek-objek dari kelas yang berbeda.
        // Implementasi metode serang() akan berbeda tergantung pada subclass (Warrior, Archer, Mage).
        for (Karakter k : daftarKarakter) {
            k.serang(); // Memanggil metode serang() yang di-override di masing-masing subclass
        }

        System.out.println("\n=== SERANGAN KEDUA ===");
        // Topik: Polymorphism
        // Polymorphism kembali terlihat di sini, di mana metode serang() dipanggil lagi untuk setiap objek.
        for (Karakter k : daftarKarakter) {
            k.serang(); // Implementasi metode serang() tetap sesuai dengan kelas masing-masing
        }
    }
}