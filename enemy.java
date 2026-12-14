import java.util.concurrent.ThreadLocalRandom;

public class enemy {
    String name;
    int health;
    int maxHealth;
    int damage;
    int ac;
    int xpReward;
    int goldReward;
    int randomNum;

    public void enemyType(int lvl) {

        if (lvl <= 1) {
            randomNum = ThreadLocalRandom.current().nextInt(1, 6);
        }

        else if (lvl <= 5) {
            randomNum = ThreadLocalRandom.current().nextInt(1, 11);
        }

        else if (lvl <= 10) {
            randomNum = ThreadLocalRandom.current().nextInt(1, 16);
        }

        else if (lvl < 16) {
            randomNum = ThreadLocalRandom.current().nextInt(1, 21);
        }

        else {
            randomNum = ThreadLocalRandom.current().nextInt(1, 22);
        }

        switch (randomNum) {

            case 1 -> {
                name = "Slime";
                health = 15;
                damage = 2;
                ac = 6;
                xpReward = 10;
                goldReward = 3;
            }

            case 2 -> {
                name = "Giant Rat";
                health = 20;
                damage = 3;
                ac = 8;
                xpReward = 15;
                goldReward = 5;
            }

            case 3 -> {
                name = "Giant Spider";
                health = 25;
                damage = 4;
                ac = 9;
                xpReward = 20;
                goldReward = 7;
            }

            case 4 -> {
                name = "Goblin";
                health = 30;
                damage = 5;
                ac = 10;
                xpReward = 25;
                goldReward = 10;
            }

            case 5 -> {
                name = "Wolf";
                health = 35;
                damage = 6;
                ac = 11;
                xpReward = 30;
                goldReward = 12;
            }

            case 6 -> {
                name = "Skeleton";
                health = 45;
                damage = 7;
                ac = 12;
                xpReward = 45;
                goldReward = 18;
            }

            case 7 -> {
                name = "Bandit";
                health = 50;
                damage = 8;
                ac = 13;
                xpReward = 55;
                goldReward = 30;
            }

            case 8 -> {
                name = "Dire Wolf";
                health = 60;
                damage = 9;
                ac = 12;
                xpReward = 65;
                goldReward = 25;
            }

            case 9 -> {
                name = "Orc";
                health = 75;
                damage = 11;
                ac = 13;
                xpReward = 80;
                goldReward = 35;
            }

            case 10 -> {
                name = "Ghoul";
                health = 85;
                damage = 12;
                ac = 14;
                xpReward = 100;
                goldReward = 40;
            }

            case 11 -> {
                name = "Hobgoblin";
                health = 100;
                damage = 14;
                ac = 15;
                xpReward = 125;
                goldReward = 50;
            }

            case 12 -> {
                name = "Wraith";
                health = 115;
                damage = 16;
                ac = 14;
                xpReward = 150;
                goldReward = 65;
            }

            case 13 -> {
                name = "Ogre";
                health = 140;
                damage = 18;
                ac = 13;
                xpReward = 180;
                goldReward = 80;
            }

            case 14 -> {
                name = "Troll";
                health = 165;
                damage = 20;
                ac = 15;
                xpReward = 220;
                goldReward = 100;
            }

            case 15 -> {
                name = "Minotaur";
                health = 190;
                damage = 23;
                ac = 16;
                xpReward = 275;
                goldReward = 125;
            }

            case 16 -> {
                name = "Stone Golem";
                health = 230;
                damage = 25;
                ac = 19;
                xpReward = 350;
                goldReward = 175;
            }

            case 17 -> {
                name = "Death Knight";
                health = 260;
                damage = 28;
                ac = 20;
                xpReward = 425;
                goldReward = 225;
            }

            case 18 -> {
                name = "Chimera";
                health = 300;
                damage = 32;
                ac = 17;
                xpReward = 500;
                goldReward = 275;
            }

            case 19 -> {
                name = "Lich";
                health = 350;
                damage = 38;
                ac = 18;
                xpReward = 650;
                goldReward = 350;
            }

            case 20 -> {
                name = "Greater Demon";
                health = 425;
                damage = 45;
                ac = 21;
                xpReward = 850;
                goldReward = 500;
            }

            case 21 -> {
                name = "Ancient Dragon";
                health = 600;
                damage = 60;
                ac = 23;
                xpReward = 1500;
                goldReward = 1000;
            }
        }

        maxHealth = health;
    }

    public void displayStats() {
        System.out.printf("""
        ===========================
        Enemy: %s
        Health: %d/%d
        Damage: %d
        AC: %d
        ===========================
        """, name, health, maxHealth, damage, ac);
    }

    public boolean isAlive() {
        return health > 0;
    }
}