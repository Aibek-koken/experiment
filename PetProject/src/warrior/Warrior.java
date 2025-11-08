package warrior;

import armors.*;
import weapons.Weapon;

public class Warrior {
    private boolean alive=true;
    private int health = 100;
    private String name;
    private ChesArmor chesArmor;
    private Helmet helmet;
    private LegArmor legarmor;
    private Pants pants;
    private Weapon weapon;


    public void attack (Warrior warrior){
        int damage = weapon.damage;

        while(damage > 0) {
            if(warrior.helmet != null && warrior.helmet.getGonnaStand() > 0){
                System.out.println("damaging helmet!");
                damage = attacingArmor(damage,warrior.helmet);
            }
            else if(warrior.legarmor != null && warrior.legarmor.getGonnaStand() > 0){
                System.out.println("damaging leg armor!");
                damage = attacingArmor(damage,warrior.legarmor);
            }
            else if(warrior.pants != null && warrior.pants.getGonnaStand() > 0){
                System.out.println("damaging pants!");
                damage = attacingArmor(damage,warrior.pants);
            }
            else if (warrior.chesArmor != null && warrior.chesArmor.getGonnaStand() > 0){
                System.out.println("damaging ches Armor!");
                damage = attacingArmor(damage,warrior.chesArmor);
            }else if(health > damage){
                System.out.println("damaging health!");
                System.out.println(warrior.getHealth() + " - " + damage);
                warrior.setHealth(health-=damage);
                if(warrior.getHealth() <1){
                    warrior.alive = false;
                    System.out.println("||| -enemy |||");
                    damage = 0;
                }
                damage = 0;
                System.out.println("health: " + warrior.getHealth());
            }
        }
    }
    public int attacingArmor(int damage,Armor armor){
        System.out.println(armor.getGonnaStand() + " - " + damage);
        if(damage >= armor.getGonnaStand()){
            damage = damage - armor.getGonnaStand();
            armor.setGonnaStand(0);
            System.out.println(armor.damaged());
        }else {
            armor.attacked(damage);
            damage = 0;
        }
        return damage;
    }
    public Warrior(String name, ChesArmor chesArmor) {
        this.name = name;
        this.chesArmor = chesArmor;
        System.out.println(name + " has been created");
    }

    public Warrior(String name, ChesArmor chesArmor, Helmet helmet) {
        this.name = name;
        this.chesArmor = chesArmor;
        this.helmet = helmet;
        System.out.println(name + " has been created");
    }

    public Warrior(String name, ChesArmor chesArmor, Helmet helmet, LegArmor legarmor) {
        this.name = name;
        this.chesArmor = chesArmor;
        this.helmet = helmet;
        this.legarmor = legarmor;
        System.out.println(name + " has been created");
    }

    public Warrior(String name, ChesArmor chesArmor, Helmet helmet, LegArmor legarmor, Pants pants) {
        this.name = name;
        this.chesArmor = chesArmor;
        this.helmet = helmet;
        this.legarmor = legarmor;
        this.pants = pants;
        System.out.println(name + " has been created");
    }

    public Warrior(String name, ChesArmor chesArmor, Helmet helmet, LegArmor legarmor, Pants pants, Weapon weapon) {
        this.name = name;
        this.chesArmor = chesArmor;
        this.helmet = helmet;
        this.legarmor = legarmor;
        this.pants = pants;
        this.weapon = weapon;
        System.out.println(name + " has been created");
    }

    public boolean isAlive() {
        return alive;
    }

    public void setAlive(boolean alive) {
        this.alive = alive;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }
}
