package se.dsve.character;

public class FireEnchantment extends WeaponDecorator {
    private static final int FIRE_DAMAGE_BONUS = 5;

    public FireEnchantment(WeaponComponent decoratedWeapon) {
        super(decoratedWeapon);
    }

    @Override
    public String getName() {
        return decoratedWeapon.getName() + " of Fire";
    }

    @Override
    public int getDamage() {
        return decoratedWeapon.getDamage() + FIRE_DAMAGE_BONUS;
    }
}
