import java.util.*;

public class zombie extends Entity {
    private int damage;
    public zombie (int health, int type, int damage){
        super(health, type);
        this.damage = damage;
    }
    public int getDamage(zombie a){
        return damage;
    }
    static ArrayList<zombie> unspawnedZombies = new ArrayList <zombie>();
    public static void addZombie(int health, int type, int damage){
        unspawnedZombies.add(new zombie(health, type, damage));
    }
}
