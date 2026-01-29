package se.dsve.combat;

import org.junit.jupiter.api.Test;
import se.dsve.character.Player;
import se.dsve.character.Weapon;
import se.dsve.monster.Boss;
import se.dsve.monster.Monster;

import static org.junit.jupiter.api.Assertions.*;

public class CombatServiceTest {
    private final CombatService combatService = new CombatService();

    @Test
    void fight_playerStronger_shouldWin() {
        Player player = new Player("Hero", 100, new Weapon("Sword", 50));
        Monster monster = new Monster("Weak Goblin", 10 ,1,10,10);

        CombatResult result = combatService.fight(player, monster);

        assertEquals(CombatResult.PLAYER_WIN, result);
        assertTrue(player.getHp() > 0);
    }

    @Test
    void fight_monsterStronger_shouldWin() {
        Player player = new Player("Weak Hero", 100, new Weapon("Sword", 50));
        Monster monster = new Monster("Dragon", 100 ,1000,1000,1000);

        CombatResult result = combatService.fight(player, monster);

        assertEquals(CombatResult.PLAYER_LOSS, result);
        assertTrue(player.getHp() <= 0);
//        assertTrue(player.getHp() == 0);
    }
}
