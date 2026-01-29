package se.dsve.character;

public class Weapon {
    private String name;
    private int damage;

    public Weapon(String name, int damage) {
        this.name = name;
        this.damage = damage;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getDamage() {
        return damage;
    }

    public void upgradeWeaponInShop() {
        this.damage += Math.round(this.damage * 0.1f);
    }

    public void upgradeWeaponOnLevelUp() {
        this.damage += 5;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }
}
