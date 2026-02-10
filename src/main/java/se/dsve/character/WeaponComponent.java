package se.dsve.character;

/**
 * Interface for all weapon components (base weapons and decorators).
 */
public interface WeaponComponent {
    /**
     * Gets the name of the weapon, including any active enchantments.
     * 
     * @return The descriptive name.
     */
    String getName();

    /**
     * Gets the total damage of the weapon component.
     * 
     * @return The damage value.
     */
    int getDamage();

    /**
     * Upgrades the base weapon damage based on shop purchase.
     */
    void upgradeInShop();

    /**
     * Upgrades the base weapon damage based on player level up.
     */
    void upgradeOnLevelUp();

    /**
     * Sets the base damage. Mainly used for difficulty setting.
     * 
     * @param damage The new damage value.
     */
    void setDamage(int damage);
}
