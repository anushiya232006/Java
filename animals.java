import java.util.Scanner;

public class Animals {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int heads = sc.nextInt();
        int legs = sc.nextInt();

       
        if (legs % 2 != 0) {
            System.out.println("Invalid Input");
        } else {
            int rabbits = (legs - 2 * heads) / 2;
            int chickens = heads - rabbits;

            System.out.println("Chickens: " + chickens);
            System.out.println("Rabbits: " + rabbits);
        }
    }
}
