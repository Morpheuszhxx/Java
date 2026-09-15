public class Entity{
    private int health;
    private int type;
    public Entity(){
        health = 100;
    }
    public Entity(int health, int type){
        this.health = health;
        this.type = type;
    }
    public int getHealth() {
        return health;
    }

    public void setHealth(int amount) {
        health = amount;
    }
    public void damage(int amount){
        health -= amount;
    }
    public boolean isAlive(Entity x){
        if(x.getHealth() <= 0){
            return false;
        }
        else{
            return true;
        }
    }
    public int getDamage(){
        if(type == 0){
            return 50;
        }
        if(type == 1){
            return 25;
        }
        if(type == 2){
            return 75;
        }
        if(type == 3){
            return 50;
        }
        if(type == 4){
            return 25;
        }
        if(type == 5){
            return 15;
        }
        if(type == 6){
            return 0;
        }
        if(type == 7){
            return 0;
        }
        if(type == 8){
            return 100;
        }
        if(type == 9){
            return 150;
        }
        else{
            return 0;
        }
    }
    public String getType(){
        if(type == 0){
            return "|normal  |";
        }
        else if (type == 1){
            return "|flag    |";
        }
        else if (type == 2){
            return "|cone    |";
        }
        else if (type == 3){
            return "|bucket  |";
        }
        else if (type == 4){
            return "|door    |";
        }
        else if (type == 5){
            return "|peasho  |";
        }
        else if (type == 6){
            return "|sunflo  |";
        }
        else if (type == 7){
            return "|wallnut |";
        }
        else if (type == 8){
            return "|cherry  |";
        }
        else if (type == 9){
            return "|mine    |";
        }
        else if (type == -1){
            return "|        |";
        }
        else {
            return "N/A";
        }
    }
    public int getnType() {
        return type;
    }
    public int getCost() {
        if (type == 5) {
            return 100;
        }
        if(type == 6) {
            return 50;
        }
        if (type == 7){
            return 25;
        }
        if(type == 8){
            return 50;
        }
        if(type == 9){
            return 25;
        }
        else{
            return 0;
        }
    }

}