package FightingGame;

import java.util.Random;

public class Gamer {
    private String name;
    private int health;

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

    public Gamer(String name, int health) {
        this.name = name;
        this.health = health;
    }

    public Gamer(){

    }
    public void attack(Gamer gamer){
        Random random=new Random();
        int attack=random.nextInt(20)+1;
        int remain= gamer.health-attack;
        remain=remain<0?0:remain;
        setHealth(remain);
        System.out.println(this.getName()+"打了"+gamer.getName()+"一下，造成了"+attack+"的伤害，还剩下"+remain+"滴血");
    }
}
