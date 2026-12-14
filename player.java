public class player {
    String name;
    String clas;
    int level = 1;
    int health;
    int maxHealth;
    int mana;
    int attack;
    int ac;
    int xp = 0;
    int gold = 0;
    int xpToNextLevel = 100;
    boolean accessSpells = false;
    inventory inventory1 = new inventory();

    public void assignStats() {
        switch (clas) {
            case "Barbarian" -> {
                health = 145;
                ac = 14;
                attack = 15;
            }
            case "Fighter" -> {
                health = 110;
                ac = 16;
                attack = 16;
            }
            case "Mage" -> {
                accessSpells = true;
                health = 75;
                ac = 12;
                attack = 14;
            }
            case "Paladin" -> {
                accessSpells = true;
                health = 95;
                ac = 18;
                attack = 16;
            }
            case "Rogue" -> {
                health = 80;
                ac = 14;
                attack = 18;
            }
        }
        maxHealth = health;
    }

    public void displayStats() {
        System.out.printf("""
        ===========================
        Name: %s
        Health: %d
        AC: %d
        Attack: %d
        """, name, health, ac, attack);
    }

    public void gainXp(int amount) {

    xp += amount;

    System.out.printf("You gained %d XP!\n", amount);

    while (xp >= xpToNextLevel) {

        xp -= xpToNextLevel;
        level++;

        maxHealth += 10;
        health = Math.min(maxHealth, health + 10);
        attack += 2;

        if (level % 3 == 0) {
            ac++;
        }

        xpToNextLevel = level * 100;

        System.out.printf("""

            ===========================
                 LEVEL UP!
            ===========================
            You reached level %d!
            Maximum Health: %d
            Current Health: %d
            Attack: %d
            AC: %d
            ===========================
            """,
            level, maxHealth, health, attack, ac
        );
    }

    System.out.printf(
        "Level: %d | XP: %d/%d\n",
        level, xp, xpToNextLevel
    );
}
}