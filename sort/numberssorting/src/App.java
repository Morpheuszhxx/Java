import java.util.ArrayList;
//import java.util.Random;
//import java.lang.Math;

public class App {
    public static void main(String[] args) throws Exception {

        
        ArrayList<Integer> numbers = new ArrayList<>();
        ArrayList<Integer> numbers1 = new ArrayList<>();
        for (int i = 0; i <= 9; i++){
            numbers.add((int)((Math.random()*10)));
            
        }
        for (int i = 0; i < numbers.size(); i++) {

            System.out.print(numbers.get(i));
            System.out.println(" ");
            
        }
        System.out.println("BREAK");
        int b = 0;
        while (/*numbers1.size() < numbers.size()-1*/b < 5){

        
            for (int i = 0; i < numbers.size() - 1; i++) {
                numbers1.add(numbers.get(i));
                numbers1.add(numbers.get(i+1));
                if (numbers1.get(i) > numbers1.get(i+1)){
                    int temp = numbers1.get(i);
                //int temp1 = numbers1.get(1);
                /*numbers1.remove(0);
                numbers1.remove(1);
                numbers1.add(temp);
                numbers1.add(temp1, 1);
                */
                    numbers1.set(i, temp);
                
            }
        }
/*             int temp = numbers.get(i);
            int temp3 = 0;
            if (temp3 == 1) {
                numbers1.add(i);
                
            }
            else if (temp3 != 1) {
                i = 0;
            }
//            int temp2 = numbers1.get(i);
//            System.out.println(temp2);*/
        }
            int temp2 = numbers1.get(0);
            int temp3 = numbers1.get(1);
            System.out.println(temp2);
            System.out.println(temp3);        
    }
}
