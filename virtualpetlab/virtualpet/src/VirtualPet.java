public class VirtualPet {
    private String name = "";
    private int energy = 0;
    private int weight = 0;
    private int age = 0;
    private int agem = 0;
    private int happiness = 0;

    public VirtualPet(String name, int weight, int age, int age0){
        this.name = name;
        this.weight = weight;
        this.age = age;
        this.agem = age0;
    }
    public String getName(){
        return name;
    }

    public String toString(){
        return "pet " + name + " | age " + age + "years " + agem  + " months" + " | weight " + weight + " | energy" + energy;
    }

    public void feed(){
        energy++;
        weight++;
        if (energy > 10){
            energy = 10;
        }
    }

    public int getEnergyLevel(){
        return energy;
    }

    public int getHappinessLevel(){
        return happiness;
    }

    public void play(){
        happiness++;
        weight--;
    }

    public void updateStatus(){
        energy--;
        happiness--;
    }
}
