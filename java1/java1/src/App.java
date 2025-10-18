import java.util.ArrayList;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner prompt = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();
        ArrayList<Double> list1 = new ArrayList<>();
        System.out.println("Would you like to add an entry? Y/N");
        String prompt1 = prompt.nextLine();

        int i = 0;
        while (i < 1) {
            if ("Y".equals(prompt1)) {
                System.out.println("What type of entry is this? Gain/Loss");
                String prompt2 = prompt.nextLine();
                System.out.println("How much money?");
                Double prompt3 = prompt.nextDouble();
                list.add(prompt2);
                list1.add(prompt3);

            }
            else if ("N".equals(prompt1)) {
                return;
            }

            
        }


    }
}
