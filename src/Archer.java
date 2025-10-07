public class Archer extends Karakter { // Topik: Inheritance
    // Kelas Archer adalah subclass dari kelas abstrak Karakter.
    // Dengan inheritance, Archer mewarisi atribut dan metode dari kelas Karakter.
    private int jumlahPanah; // Atribut khusus untuk kelas Archer.

    // Constructor untuk menginisialisasi objek Archer.
    public Archer(String nama, int health, int damageDasar, int jumlahPanah) {
        // Memanggil constructor dari kelas induk (Karakter) menggunakan super().
        super(nama, health, damageDasar);
        this.jumlahPanah = jumlahPanah; // Menginisialisasi atribut khusus Archer.
    }

    @Override
    public void serang() { // Topik: Polymorphism
        // Metode serang() di-override dari kelas abstrak Karakter.
        // Implementasi metode ini spesifik untuk Archer.
        if (jumlahPanah > 0) {
            // Menghitung damage dengan tambahan nilai acak.
            int damage = damageDasar + (int)(Math.random() * 20);
            jumlahPanah--; // Mengurangi jumlah panah setelah menyerang.
            System.out.println(nama + " menembakkan panah! Damage: " + damage + " | Sisa panah: " + jumlahPanah);
        } else {
            // Menangani kasus ketika Archer kehabisan panah.
            System.out.println(nama + " kehabisan panah!");
        }
    }

    @Override
    public void infoKarakter() { // Topik: Polymorphism
        // Metode infoKarakter() di-override dari kelas abstrak Karakter.
        // Memanggil implementasi dari kelas induk menggunakan super.infoKarakter().
        super.infoKarakter();
        // Menambahkan informasi tambahan yang spesifik untuk Archer.
        System.out.println("Jumlah Panah: " + jumlahPanah);
    }
}