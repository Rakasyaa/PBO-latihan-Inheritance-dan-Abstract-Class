public class App {
    public static void main(String[] args) {
        // Membuat array karakter
        Karakter[] daftarKarakter = {
            new Warrior("Ardan", 200, 50, "Pedang Besar"),
            new Archer("Lira", 150, 35, 5),
            new Mage("Eldon", 120, 40, 50)
        };

        System.out.println("=== INFORMASI KARAKTER ===");
        for (Karakter k : daftarKarakter) {
            k.infoKarakter();
            System.out.println("--------------------------");
        }

        System.out.println("\n=== SIMULASI SERANGAN ===");
        for (Karakter k : daftarKarakter) {
            k.serang();
        }

        System.out.println("\n=== SERANGAN KEDUA ===");
        for (Karakter k : daftarKarakter) {
            k.serang();
        }
    }
}
