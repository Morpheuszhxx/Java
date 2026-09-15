import java.util.*;

public class Game {
    private int sun = 100;
    private boolean whileLoop = true;
    private int stage = 0;
    Entity[] lane = new Entity[9];
    Scanner s = new Scanner(System.in);
    private int userInput = 0;
    private int userInput1 = 0;
    private int zombiecount = 0;
    private int aa = 0;
    private boolean stageover = false;
    //default fill array with type -1 values

    public void fill() {
        for (int i = 0; i < lane.length; i++) {
            lane[i] = new Entity(0, -1);
        }
    }
    private void incrementStage(){
        stage++;
    }
    private void placePlant(int type, int location) {
        if (location < 0 || location >= lane.length) {
            System.out.println("You did not input an int inside the accepted range.");
            return;
        }

        if (lane[location].getnType() != -1) {
            System.out.println("That spot is already occupied.");
            return;
        }
        int cost = new Entity(0, type).getCost();

        if (sun < cost) {
            System.out.println("Not enough sun!");
            return;
        }

        lane[location] = new plant(cost, 100, type);
        sun -= cost;
    }

//        method to add suns

    private void suns() {
        sun += 25;
    }


    private void damageZombie(int plantloc) {
        if (plantloc < 0 || plantloc >= lane.length) {
            return;
        }
        if (lane[plantloc].getnType() < 5) {
            return;
        }

        int dmg = lane[plantloc].getDamage();

        for (int i = plantloc + 1; i < lane.length; i++) {
            if (lane[i].getnType() >= 0 && lane[i].getnType() < 5) {
                lane[i].damage(dmg);
                break;
            }
        }
    }

    private void advanceZombie(int zombieloc) {

        if (zombieloc < 0 || zombieloc >= lane.length) {
            return;
        }

        if (zombieloc == 0) {
            System.out.println("The zombies ate your brains!");
            whileLoop = false;
            return;
        }

        if (lane[zombieloc - 1].getnType() >= 5) {
            lane[zombieloc - 1].damage(lane[zombieloc].getDamage());
            return;
        }

        lane[zombieloc - 1] = new zombie (lane[zombieloc].getHealth(),
                            lane[zombieloc].getnType(), lane[zombieloc].getDamage());
        lane[zombieloc] = new Entity(0, -1);
    }


    public void game() {
        fill();
        while (whileLoop) {

            if (stage == 0) {
                System.out.println("Stage 1: Tutorial");
                System.out.println("You have " + sun + " suns.");
                System.out.println("Type 5 to buy a peashooter");

                userInput = s.nextInt();

                if (userInput == 5) {
                    System.out.println("Where do you want to place this plant? Return 1");
                    userInput1 = s.nextInt() - 1;

                    if (userInput1 < 0 || userInput1 > 8) {
                        System.out.println("Invalid location. Auto-adjusted to position 1.");
                        userInput1 = 0;
                    }

                    placePlant(userInput, userInput1);
                } else {
                    System.out.println("You did not input one, try again");
                    continue;
                }
                zombie.addZombie(0,-1,0);
                zombie.addZombie(50, 0, 25);
                zombie.addZombie(50, 0, 25);


                for (int i = zombie.unspawnedZombies.size() - 1; i >= 0; i--) {
                    if(zombie.unspawnedZombies.get(i).getnType() == -1){

                    }
//                    for (int j = lane.length - 1; j >= 0; j--){
                        if(zombie.unspawnedZombies.get(i).getnType() != -1){
                            lane[8] = zombie.unspawnedZombies.remove(i);
                        }
//                    }


                }
                if(stageover == true){
                    incrementStage();
                    stageover = false;
                }
//               stage = 1;
            }
            if(stage == 1){
                System.out.println("Stage 1: Lawn, 1 Lane");
                System.out.println("New plant, Sunflower, '6'");
                System.out.println("Try placing an sunflower.");
                if(s.hasNextInt()){
                    userInput = s.nextInt();
                    if(userInput != 6){
                        System.out.println("6 not inputted, auto adjusted to 6");
                        userInput = 6;
                    }
                }
                else{
                    System.out.println("you did not return 6, it is auto inputted");
                    userInput = 6;
                }
                System.out.println("now, where?");
                if(s.hasNextInt()){
                    userInput1 = s.nextInt();
                }
                placePlant(userInput, userInput1);

            }
//      game loop (2)
//            System.out.print("|");
            for (int i = 0; i < lane.length; i++) {
                if (lane[i].getnType() >= 5) {
                    damageZombie(i);

                }


//      check for zombie hp is not 0
                System.out.print(lane[i].getType());
                if (lane[i].getnType() >= 0 && lane[i].getnType() < 5 &&
                        lane[i].getHealth() <= 0) {
                    lane[i] = new Entity(0, -1);
                }



            }
            // advance the zombies
            for (int i = 0; i < lane.length; i++) {
                if (lane[i].getnType() >= 0 && lane[i].getnType() < 5) {
                    advanceZombie(i);
                    break;
                }
            }
            //check when stage cleared
            zombiecount = 0;
            for ( int j = 0; j < lane.length - 1; j++){
                if (lane[j].getnType() < 5 && lane[j].getnType() != -1) {
                    zombiecount++;
                }
            }

            if (zombiecount == 0){


                stageover = true;
            }
//            System.out.print("|");
//          1s tick time + add sun
            try {
                Thread.sleep(1000);
                suns();
            } catch (InterruptedException e) {

            }

//          clear console

            for (int i = 0; i < 60; i++) {
                System.out.println();
                aa++;
            }
            if(stageover){
                System.out.println("stage cleared!");
                fill();
                stageover = false;
//                stage++;
            }
/*             if (aa % 60 == 0){
                int tempinput;
                System.out.println("Actions?");
                System.out.println("return 1 to place new plant");
                System.out.println("return 2 to exit game");
                tempinput = s.nextInt();
                if(tempinput == 1){
                    System.out.println("where do you want to place this?");
                    System.out.println("what type of plant?");
                    tempinput = s.nextInt();
                    lane[tempinput] = new Entity();
                }
            }
*/
        }

    }
}


