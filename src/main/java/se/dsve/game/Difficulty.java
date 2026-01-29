package se.dsve.game;

public enum Difficulty {
    EASY(100, 50, 10),
    MEDIUM(50, 25, 5),
    HARD(25, 10, 2);

    private final int startHp;
    private final int levelXp;
    private final int weaponDamage;

    Difficulty(int startHp, int levelXp, int weaponDamage) {
        this.startHp = startHp;
        this.levelXp = levelXp;
        this.weaponDamage = weaponDamage;
    }

    public int getStartHp() {
        return startHp;
    }

    public int getLevelXp() {
        return levelXp;
    }

    public int getWeaponDamage() {
        return weaponDamage;
    }
}
