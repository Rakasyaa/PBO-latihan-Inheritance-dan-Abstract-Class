public class Archer extends Karakter {
    private int jumlahPanah;

    public Archer(String nama, int health, int damageDasar, int jumlahPanah) {
        super(nama, health, damageDasar);
        this.jumlahPanah = jumlahPanah;
    }

    @Override
    public void serang() {
        if (jumlahPanah > 0) {
            int damage = damageDasar + (int)(Math.random() * 20);
            jumlahPanah--;
            System.out.println(nama + " menembakkan panah! Damage: " + damage + " | Sisa panah: " + jumlahPanah);
        } else {
            System.out.println(nama + " kehabisan panah!");
        }
    }

    @Override
    public void infoKarakter() {
        super.infoKarakter();
        System.out.println("Jumlah Panah: " + jumlahPanah);
    }
}