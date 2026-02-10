package se.dsve.shop;

import org.junit.jupiter.api.Test;
import se.dsve.character.BaseWeapon;
import se.dsve.character.Player;
import static org.junit.jupiter.api.Assertions.*;

public class ShopCommandTest {
    @Test
    void testUpgradeWeaponCommand() {
        Player player = new Player("Hero", 100, new BaseWeapon("Sword", 10));
        player.addGold(100);
        ShopCommand cmd = new UpgradeWeaponCommand(75);

        assertTrue(cmd.canExecute(player));
        cmd.execute(player);

        assertEquals(25, player.getGoldAmount());
        assertEquals(11, player.getWeapon().getDamage());
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Test
    void testRestoreHealthCommand() {
        Player player = new Player("Hero", 100, new BaseWeapon("Sword", 10));
        player.takeDamage(50);
        player.addGold(100);

        ShopCommand cmd = new RestoreHealthCommand(100);
        cmd.execute(player);

        assertEquals(0, player.getGoldAmount());
        assertEquals(100, player.getHp());
    }
}
