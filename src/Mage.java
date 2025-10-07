public class Mage extends Karakter {
    private int mana;

    public Mage(String nama, int health, int damageDasar, int mana) {
        super(nama, health, damageDasar);
        this.mana = mana;
    }

    @Override
    public void serang() {
        if (mana >= 10) {
            int bonus = (int)(Math.random() * 40);
            int totalDamage = damageDasar + bonus;
            mana -= 10;
            System.out.println(nama + " melemparkan sihir! Damage: " + totalDamage + " | Mana tersisa: " + mana);
        } else {
            System.out.println(nama + " kehabisan mana untuk menyerang!");
        }
    }

    @Override
    public void infoKarakter() {
        super.infoKarakter();
        System.out.println("Mana: " + mana);
    }
}
