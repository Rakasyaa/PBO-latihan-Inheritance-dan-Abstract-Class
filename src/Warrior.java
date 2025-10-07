public class Warrior extends Karakter {
    private String senjata;

    public Warrior(String nama, int health, int damageDasar, String senjata) {
        super(nama, health, damageDasar);
        this.senjata = senjata;
    }

    @Override
    public void serang() {
        int damage = damageDasar + (int)(Math.random() * 30); // serangan kuat tapi tidak stabil
        System.out.println(nama + " mengayunkan " + senjata + " dengan kekuatan besar! Damage: " + damage);
    }

    @Override
    public void infoKarakter() {
        super.infoKarakter();
        System.out.println("Senjata: " + senjata);
    }
}