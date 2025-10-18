import java.util.ArrayList;

public class App {
    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < 500000; i++) {
            numbers.add((int)(Math.random() * 10));
        }

        System.out.println("unsort" + numbers);


        for (int i = 0; i < numbers.size() - 1; i++) {
            for (int j = 0; j < numbers.size() - 1 - i; j++) {
                if (numbers.get(j) > numbers.get(j + 1)) {
                    int temp0 = numbers.get(j);
                    numbers.set(i, numbers.get(j + 1));
                    numbers.set(j + 1, temp0);
                }
            }
        }

        System.out.println("sort" + numbers);
        System.out.println("end");
    }
}