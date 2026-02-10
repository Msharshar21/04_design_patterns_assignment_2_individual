package se.dsve.shop;

import se.dsve.character.Player;

public class UpgradeWeaponCommand implements ShopCommand {
    private final int cost;

    public UpgradeWeaponCommand(int cost) {
        this.cost = cost;
    }

    @Override
    public void execute(Player player) {
        player.upgradeWeaponInShop(cost);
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
        return "Upgrade Weapon (+10% Damage)";
    }
}
