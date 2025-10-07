public interface Kemampuan { // Topik: Interface
    // Interface adalah kontrak yang mendefinisikan metode yang harus diimplementasikan oleh kelas yang menggunakannya.
    // Dalam hal ini, interface Kemampuan mendefinisikan dua metode: serang() dan infoKarakter().
    // Semua kelas yang mengimplementasikan interface ini wajib menyediakan implementasi untuk kedua metode tersebut.

    void serang(); // Topik: Polymorphism
    // Metode ini adalah deklarasi abstrak yang harus diimplementasikan oleh kelas yang mengimplementasikan interface ini.
    // Polymorphism memungkinkan metode ini dipanggil melalui referensi interface, tetapi implementasi spesifiknya bergantung pada kelas yang menggunakannya.

    void infoKarakter(); // Topik: Polymorphism
    // Sama seperti metode serang(), metode ini juga harus diimplementasikan oleh kelas yang mengimplementasikan interface ini.
    // Polymorphism memungkinkan metode ini dipanggil pada objek dari berbagai kelas yang mengimplementasikan interface ini.
}