package se.dsve.character;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class WeaponDecoratorTest {
    @Test
    void testDecoratorStacking() {
        WeaponComponent sword = new BaseWeapon("Sword", 10);
        sword = new FireEnchantment(sword);

        assertEquals("Sword of Fire", sword.getName());
        assertEquals(15, sword.getDamage());
    }

    @Test
    void testDoubleStacking() {
        WeaponComponent sword = new BaseWeapon("Sword", 10);
        sword = new FireEnchantment(sword);
        sword = new FireEnchantment(sword);

        assertEquals("Sword of Fire of Fire", sword.getName());
        assertEquals(20, sword.getDamage());
    }
}
