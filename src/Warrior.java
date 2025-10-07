public class Warrior extends Karakter { // Topik: Inheritance
    // Kelas Warrior adalah subclass dari kelas abstrak Karakter.
    // Dengan inheritance, Warrior mewarisi atribut dan metode dari kelas Karakter.
    private String senjata; // Atribut khusus untuk kelas Warrior.

    // Constructor untuk menginisialisasi objek Warrior.
    public Warrior(String nama, int health, int damageDasar, String senjata) {
        // Memanggil constructor dari kelas induk (Karakter) menggunakan super().
        super(nama, health, damageDasar);
        this.senjata = senjata; // Menginisialisasi atribut khusus Warrior.
    }

    @Override
    public void serang() { // Topik: Polymorphism
        // Metode serang() di-override dari kelas abstrak Karakter.
        // Implementasi metode ini spesifik untuk Warrior.
        int damage = damageDasar + (int)(Math.random() * 30); // Serangan kuat tapi tidak stabil.
        System.out.println(nama + " mengayunkan " + senjata + " dengan kekuatan besar! Damage: " + damage);
    }

    @Override
    public void infoKarakter() { // Topik: Polymorphism
        // Metode infoKarakter() di-override dari kelas abstrak Karakter.
        // Memanggil implementasi dari kelas induk menggunakan super.infoKarakter().
        super.infoKarakter();
        // Menambahkan informasi tambahan yang spesifik untuk Warrior.
        System.out.println("Senjata: " + senjata);
    }
}