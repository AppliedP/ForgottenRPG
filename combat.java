import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

public class combat {

    boolean dodging;
    boolean defending;
    boolean fled;

    public void startCombat(player p, enemy e, weapon[] weapons,
                            Scanner keyboard) {

        dodging = false;
        defending = false;
        fled = false;

        System.out.printf("\nA %s has appeared!\n", e.name);
        e.displayStats();

        while (p.health > 0 && e.health > 0 && !fled) {

            dodging = false;
            defending = false;

            System.out.printf("""

                ===========================
                COMBAT
                ===========================
                Your Health: %d
                %s Health: %d/%d
                ===========================
                1. Attack
                2. Dodge
                3. Defend
                4. Flee
                ===========================
                """, p.health, e.name, e.health, e.maxHealth);

            if (!keyboard.hasNextInt()) {
                keyboard.next();
                System.out.println("Invalid selection.");
                continue;
            }

            int choice = keyboard.nextInt();

            switch (choice) {

                case 1 -> {
                    if (!playerAttack(p, e, weapons, keyboard)) {
                        continue;
                    }
                }

                case 2 -> {
                    dodging = true;
                    System.out.println("You prepare to dodge.");
                }

                case 3 -> {
                    defending = true;
                    System.out.println("You prepare to defend.");
                }

                case 4 -> {
                    attemptFlee();
                }

                default -> {
                    System.out.println("Invalid selection.");
                    continue;
                }
            }

            if (e.health > 0 && !fled) {
                enemyAttack(p, e);
            }
        }

        if (p.health <= 0) {
            System.out.println("You have been defeated.");
        }

        else if (e.health <= 0) {
            victory(p, e);
        }

        else if (fled) {
            System.out.println("You escaped combat.");
        }
    }


    public boolean playerAttack(player p, enemy e,
                                weapon[] weapons, Scanner keyboard) {

        System.out.println("Choose your weapon:");

        for (int i = 0; i < weapons.length; i++) {
            System.out.printf(
                "%d. %s | Damage: %d | Reach: %d\n",
                i + 1,
                weapons[i].name,
                weapons[i].damage,
                weapons[i].reach
            );
        }

        System.out.println("0. Cancel");

        if (!keyboard.hasNextInt()) {
            keyboard.next();
            System.out.println("Invalid selection.");
            return false;
        }

        int choice = keyboard.nextInt();

        if (choice == 0) {
            return false;
        }

        if (choice < 1 || choice > weapons.length) {
            System.out.println("Invalid weapon.");
            return false;
        }

        weapon selectedWeapon = weapons[choice - 1];

        int roll = ThreadLocalRandom.current().nextInt(1, 21);

        int attackModifier = (p.attack - 10) / 2;
        int attackRoll = roll + attackModifier;

        System.out.printf("You rolled a %d + %d = %d\n",
            roll, attackModifier, attackRoll);

        if (roll == 1) {
            System.out.println("Critical miss!");
        }

        else if (attackRoll >= e.ac || roll == 20) {

            int damageDealt = ThreadLocalRandom.current()
                .nextInt(1, selectedWeapon.damage + 1);

            damageDealt += attackModifier;
            damageDealt = Math.max(1, damageDealt);

            if (roll == 20) {
                damageDealt *= 2;
                System.out.println("CRITICAL HIT!");
            }

            e.health -= damageDealt;
            e.health = Math.max(0, e.health);

            System.out.printf(
                "You hit the %s with your %s for %d damage!\n",
                e.name, selectedWeapon.name, damageDealt
            );
        }

        else {
            System.out.println("Your attack missed!");
        }

        return true;
    }


    public void enemyAttack(player p, enemy e) {

        int roll = ThreadLocalRandom.current().nextInt(1, 21);

        int attackModifier = e.damage / 4;
        int attackRoll = roll + attackModifier;

        int effectiveAC = p.ac;

        if (dodging) {
            effectiveAC += 5;
        }

        System.out.printf("\nThe %s attacks!\n", e.name);

        if (roll == 1) {
            System.out.println("The enemy critically missed!");
        }

        else if (attackRoll >= effectiveAC || roll == 20) {

            int damageDealt = ThreadLocalRandom.current()
                .nextInt(1, e.damage + 1);

            if (roll == 20) {
                damageDealt *= 2;
                System.out.println("Enemy critical hit!");
            }

            if (defending) {
                damageDealt = Math.max(1, damageDealt / 2);
                System.out.println("You blocked some of the damage!");
            }

            p.health -= damageDealt;
            p.health = Math.max(0, p.health);

            System.out.printf("You took %d damage!\n", damageDealt);
        }

        else if (dodging) {
            System.out.println("You successfully avoided the attack!");
        }

        else {
            System.out.println("The enemy missed!");
        }
    }


    public void attemptFlee() {

        int roll = ThreadLocalRandom.current().nextInt(1, 101);

        if (roll <= 50) {
            fled = true;
            System.out.println("You successfully fled!");
        }

        else {
            System.out.println("You failed to escape!");
        }
    }


    public void victory(player p, enemy e) {

        p.xp += e.xpReward;
        p.gold += e.goldReward;

        System.out.printf("""

            ===========================
                   VICTORY!
            ===========================
            You defeated the %s!
            Experience earned: %d
            Gold earned: %d
            Total experience: %d
            Total gold: %d
            Remaining health: %d
            ===========================
            """,
            e.name,
            e.xpReward,
            e.goldReward,
            p.xp,
            p.gold,
            p.health
        );
    }
}
