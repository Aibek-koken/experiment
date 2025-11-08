import armors.ChesArmor;
import armors.Helmet;
import armors.LegArmor;
import armors.Pants;
import warrior.Warrior;
import weapons.Weapon;

import java.util.Scanner;

public class Runner {
    public static void main(String[] args) {
        Warrior warrior = new Warrior("GGG",
                new ChesArmor(1),
                new Helmet(1),
                new LegArmor(1),
                new Pants(1),
                new Weapon(150));
        Warrior warrior1 = new Warrior("SSS",
                new ChesArmor(20),
                new Helmet(10),
                new LegArmor(10),
                new Pants(12),
                new Weapon(10));

        Scanner scanner = new Scanner(System.in);

        while (warrior1.isAlive() && warrior.isAlive()) {
            System.out.print("Who are attacking ? :");
            String choice = scanner.nextLine();
            makeAttack(choice,warrior,warrior1);
        }
        System.out.println("game over.Win: " + ((warrior.isAlive()) ? warrior.getName() : (warrior1.isAlive() ? warrior1.getName() : "-")) );
    }
    public static void makeAttack(String WarriorName,Warrior warrior,Warrior warrior1) {
        if (WarriorName.equals(warrior.getName())) {
            warrior.attack(warrior1);
        }else if (WarriorName.equals(warrior1.getName())) {
            warrior1.attack(warrior);
        }

    }
}