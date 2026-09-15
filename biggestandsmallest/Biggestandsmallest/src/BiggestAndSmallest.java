import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BiggestAndSmallest {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        List<Integer> list = new ArrayList<>();

        System.out.print("Number of numbers? ");
        int x = s.nextInt();

        int count = 0;
        while (count < x) {
            System.out.print("Number " + (count+1) + ": ");
            int a = s.nextInt();
            list.add(a);
            count++;
        }

        int biggest = list.get(0);
        int smallest = list.get(0);

        for (int num : list) {
            if (num > biggest) biggest = num;
            if (num < smallest) smallest = num;
        }

        System.out.println("Biggest = " + biggest);
        System.out.println("Smallest = " + smallest);


    }
}