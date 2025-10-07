abstract class Karakter implements Kemampuan {
    protected String nama;
    protected int health;
    protected int damageDasar;

    public Karakter(String nama, int health, int damageDasar) {
        this.nama = nama;
        this.health = health;
        this.damageDasar = damageDasar;
    }

    public void infoKarakter() {
        System.out.println("Nama: " + nama);
        System.out.println("Health: " + health);
        System.out.println("Damage Dasar: " + damageDasar);
    }

    public abstract void serang();
}