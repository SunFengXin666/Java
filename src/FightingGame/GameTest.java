package FightingGame;

import java.util.Random;

public class GameTest {
    public static void main(String[] args) {
        Gamer gamer1=new Gamer("孙风鑫",100);
        Gamer gamer2=new Gamer("赵锦涛",100);
        while (true){
            gamer1.attack(gamer2);
            if (gamer2.getHealth()==0){
                System.out.println(gamer1.getName()+"打死了"+gamer2.getName());
                break;
            }
            gamer2.attack(gamer1);
            if (gamer1.getHealth()==0){
                System.out.println(gamer2.getName()+"打死了"+gamer1.getName());
                break;
            }
        }

    }
}
