package se.dsve.combat;

import se.dsve.character.Player;
import se.dsve.monster.Monster;

public class CombatService {
    private static final int ROUND_DELAY_MS = 1000;

    public CombatResult fight(Player player, Monster monster) {
        System.out.println(displayStatus(player, monster));

        int round = 1;

        while (anyoneIsAlive(player, monster)) {
            System.out.println("Round: " + round++);
            executeCombatRound(player, monster);
            displayStatus(player, monster);
            pause();
        }

        return player.getCurrentHp() > 0 ? CombatResult.PLAYER_WIN : CombatResult.PLAYER_LOSS;
    }

    private void executeCombatRound(Player player, Monster monster) {
        player.attack(monster);
        if (monster.getHp() <= 0) {
            monster.attack(player);
        }
    }

    private String displayStatus(Player player, Monster monster) {
        return "Monster: " + monster.getName() + " HP: " + monster.getHp() +
                " vs " + player.getName() + " HP " + player.getCurrentHp();
    }

    private void pause() {
        try {
            Thread.sleep(ROUND_DELAY_MS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private boolean anyoneIsAlive(Player player, Monster monster) {
        return player.getCurrentHp() > 0 && monster.getHp() > 0;
    }
}
