public class Mage extends Karakter { // Topik: Inheritance
    // Kelas Mage adalah subclass dari kelas abstrak Karakter.
    // Dengan inheritance, Mage mewarisi atribut dan metode dari kelas Karakter.
    private int mana; // Atribut khusus untuk kelas Mage.

    // Constructor untuk menginisialisasi objek Mage.
    public Mage(String nama, int health, int damageDasar, int mana) {
        // Memanggil constructor dari kelas induk (Karakter) menggunakan super().
        super(nama, health, damageDasar);
        this.mana = mana; // Menginisialisasi atribut khusus Mage.
    }

    @Override
    public void serang() { // Topik: Polymorphism
        // Metode serang() di-override dari kelas abstrak Karakter.
        // Implementasi metode ini spesifik untuk Mage.
        if (mana >= 10) { // Mengecek apakah Mage memiliki cukup mana untuk menyerang.
            int bonus = (int)(Math.random() * 40); // Menghitung bonus damage secara acak.
            int totalDamage = damageDasar + bonus; // Total damage adalah damage dasar ditambah bonus.
            mana -= 10; // Mengurangi mana setelah menyerang.
            System.out.println(nama + " melemparkan sihir! Damage: " + totalDamage + " | Mana tersisa: " + mana);
        } else {
            // Menangani kasus ketika Mage kehabisan mana.
            System.out.println(nama + " kehabisan mana untuk menyerang!");
        }
    }

    @Override
    public void infoKarakter() { // Topik: Polymorphism
        // Metode infoKarakter() di-override dari kelas abstrak Karakter.
        // Memanggil implementasi dari kelas induk menggunakan super.infoKarakter().
        super.infoKarakter();
        // Menambahkan informasi tambahan yang spesifik untuk Mage.
        System.out.println("Mana: " + mana);
    }
}