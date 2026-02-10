package se.dsve.character;

public class BaseWeapon implements WeaponComponent {
    private String name;
    private int damage;

    public BaseWeapon(String name, int damage) {
        this.name = name;
        this.damage = damage;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getDamage() {
        return damage;
    }

    @Override
    public void upgradeInShop() {
        this.damage += Math.round(this.damage * 0.1f);
    }

    @Override
    public void upgradeOnLevelUp() {
        this.damage += 5;
    }

    @Override
    public void setDamage(int damage) {
        this.damage = damage;
    }
}
