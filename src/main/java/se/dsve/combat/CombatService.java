package se.dsve.combat;


public class CombatService {
    private static final int ROUND_DELAY_MS = 1000;

    public CombatResult fight(Combatant player, Combatant monster) {
        displayStatus(player, monster);

        int round = 1;

        while (anyoneIsAlive(player, monster)) {
            System.out.println("Round: " + round++);
            executeCombatRound(player, monster);
            displayStatus(player, monster);
            pause();
        }

        return player.getHp() > 0 ? CombatResult.PLAYER_WIN : CombatResult.PLAYER_LOSS;
    }

    private void executeCombatRound(Combatant player, Combatant monster) {
        player.attack();
        if (monster.getHp() <= 0) {
            monster.attack();
        }
    }

    private void displayStatus(Combatant player, Combatant monster) {
         System.out.println("Monster: " + monster.getName() + " HP: " + monster.getHp() +
                " vs " + player.getName() + " HP " + player.getHp());
    }

    private void pause() {
        try {
            Thread.sleep(ROUND_DELAY_MS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private boolean anyoneIsAlive(Combatant player, Combatant monster) {
        return player.getHp() > 0 && monster.getHp() > 0;
    }
}
