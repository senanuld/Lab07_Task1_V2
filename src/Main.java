import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("loop1: count up by 1 from 0 to 30 ");
        for (int i = 1; i <= 30; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");

            }
            System.out.println("\n");

        }
    }
}