package armors;

public abstract class Armor {
    private int gonnaStand;
    public Armor(int gonnaStand) {
        this.gonnaStand = gonnaStand;
    }
    public int getGonnaStand() {
        return gonnaStand;
    }
    public void setGonnaStand(int gonnaStand) {
        this.gonnaStand = gonnaStand;
    }
    public void attacked(int damage) {
        this.gonnaStand-=damage;
        System.out.println(this.getClass().getSimpleName()+" "+"GonnaStand: " + this.gonnaStand);
    }
    public String damaged() {
        return "-"+this.getClass().getSimpleName();
    }

}
