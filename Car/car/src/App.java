public class App {
    public static void main(String[] args) throws Exception {
//        System.out.println("Hello, World!");
        Car Car0 = new Car("Tesla Model Y", 2022, 10000);
        System.out.println(Car0.getModel(/* "model", "year", "mileage"*/));
        Car0.drive(600000);
//        System.out.println(mileage);
        Car0.toString();
    }

}


class Car {
    private String model;
    private int year;
    private double mileage;

    public Car(String curModel, int curYear, double curMileage){
        model = curModel;
        year = curYear;
        mileage = curMileage;
    }

    public String getModel() {
        return model; 
    
    
    }
    public void setModel(String newModel) {
        model = newModel;

    }
    public void drive(double distance){
        System.out.println("Vroom");
//        if System.in.read()

        
        mileage += distance;
        
    }
    public String toString() {
        return "Model" + model + " year" + year + " mileage" + mileage; 
    }
}
