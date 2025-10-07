abstract class Karakter implements Kemampuan { // Topik: Abstract Class dan Interface
    // Kelas Karakter adalah kelas abstrak yang mendefinisikan struktur dasar untuk semua jenis karakter.
    // Kelas ini juga mengimplementasikan interface Kemampuan, yang berarti harus menyediakan implementasi untuk metode yang didefinisikan di interface tersebut (jika ada).
    // Kelas abstrak tidak dapat diinstansiasi secara langsung, tetapi dapat memiliki metode konkret dan abstrak.

    protected String nama; // Atribut yang dapat diakses oleh subclass.
    protected int health;  // Atribut untuk menyimpan nilai kesehatan karakter.
    protected int damageDasar; // Atribut untuk menyimpan nilai damage dasar karakter.

    // Constructor untuk menginisialisasi atribut dasar dari semua karakter.
    public Karakter(String nama, int health, int damageDasar) {
        this.nama = nama; // Menginisialisasi nama karakter.
        this.health = health; // Menginisialisasi nilai kesehatan karakter.
        this.damageDasar = damageDasar; // Menginisialisasi nilai damage dasar karakter.
    }

    public void infoKarakter() { // Topik: Polymorphism
        // Metode ini adalah metode konkret yang dapat digunakan oleh semua subclass.
        // Subclass dapat menggunakan metode ini secara langsung atau meng-override-nya untuk menambahkan informasi tambahan.
        System.out.println("Nama: " + nama);
        System.out.println("Health: " + health);
        System.out.println("Damage Dasar: " + damageDasar);
    }

    public abstract void serang(); // Topik: Abstract Class dan Polymorphism
    // Metode abstrak ini harus diimplementasikan oleh semua subclass.
    // Polymorphism memungkinkan metode ini dipanggil melalui referensi kelas induk, tetapi implementasi spesifiknya akan bergantung pada subclass.
}