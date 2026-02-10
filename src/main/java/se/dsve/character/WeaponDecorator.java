package se.dsve.character;

public abstract class WeaponDecorator implements WeaponComponent {
    protected WeaponComponent decoratedWeapon;

    public WeaponDecorator(WeaponComponent decoratedWeapon) {
        this.decoratedWeapon = decoratedWeapon;
    }

    @Override
    public String getName() {
        return decoratedWeapon.getName();
    }

    @Override
    public int getDamage() {
        return decoratedWeapon.getDamage();
    }

    @Override
    public void upgradeInShop() {
        decoratedWeapon.upgradeInShop();
    }

    @Override
    public void upgradeOnLevelUp() {
        decoratedWeapon.upgradeOnLevelUp();
    }

    @Override
    public void setDamage(int damage) {
        decoratedWeapon.setDamage(damage);
    }
}
