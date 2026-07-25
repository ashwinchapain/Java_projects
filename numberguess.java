import java.util.Scanner;
import java.util.Random;

public class numberguess {
    public static void main(String[] args) {
        int number;
        int guess_num;
        int i = 1;
        int j = 2;
        Scanner scan = new Scanner(System.in);
        Random random_number = new Random();
        number = random_number.nextInt(1, 10);

        for (i = 1; i < 4; i++) {

            System.out.println("enter the " + i + " number: you have only three attempts");
            guess_num = scan.nextInt();

            if (guess_num == number) {
                System.out.println("you guess the correct number; the number is " + number);
                break;

            } else {
                System.out.println("you guess the wrong number you have " + j + "attempts");
                j--;
            }
        }
        System.out.println("you cannot guess the correct number The correct number is " + number);

        scan.close();
    }
}
