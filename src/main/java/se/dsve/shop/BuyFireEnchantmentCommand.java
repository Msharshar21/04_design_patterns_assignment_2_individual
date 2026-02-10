package se.dsve.shop;

import se.dsve.character.FireEnchantment;
import se.dsve.character.Player;
import se.dsve.character.WeaponComponent;

public class BuyFireEnchantmentCommand implements ShopCommand {
    private final int cost;

    public BuyFireEnchantmentCommand(int cost) {
        this.cost = cost;
    }

    @Override
    public void execute(Player player) {
        player.buyItem(cost);
        WeaponComponent decoratedWeapon = new FireEnchantment(player.getWeapon());
        player.setWeapon(decoratedWeapon);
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
        return "Buy Fire Enchantment (+5 Fire Damage)";
    }
}
