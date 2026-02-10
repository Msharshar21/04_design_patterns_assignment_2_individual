package se.dsve.shop;

import se.dsve.character.Player;

public class RestoreHealthCommand implements ShopCommand {
    private final int cost;

    public RestoreHealthCommand(int cost) {
        this.cost = cost;
    }

    @Override
    public void execute(Player player) {
        player.restoreHpInShop(cost);
    }

    @Override
    public boolean canExecute(Player player) {
        return player.getGoldAmount() >= cost;
    }

    @Override
    public int getCost() {
        return cost;
    }

    @Override
    public String getDescription() {
        return "Restore 100% Health";
    }
}
