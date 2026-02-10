package se.dsve.shop;

import se.dsve.character.Player;

public class BuyArmorCommand implements ShopCommand {
    private final int cost;
    private final int armorValue;

    public BuyArmorCommand(int cost, int armorValue) {
        this.cost = cost;
        this.armorValue = armorValue;
    }

    @Override
    public void execute(Player player) {
        player.buyItem(cost);
        player.setArmor(player.getArmor() + armorValue);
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
        return "Buy Armor (+" + armorValue + " Defense)";
    }
}
