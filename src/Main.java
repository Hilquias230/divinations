import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int chances = 3;

        while ( chances > 0) {
            int numberRandom = random.nextInt(10);
            System.out.println("--ADIVINHE O NÚMERO ENTRE 0 e 10--");
            System.out.printf("Você tem %s chances para acertar\n", chances);
            System.out.println("-------------------------- ");
            int number = scanner.nextInt();

            if (number != numberRandom) {
                System.out.printf("VOCÊ PERDEU O NÚMERO É %s \n", numberRandom);
                chances -= 1;
            } else {
                System.out.println("VOCÊ VENCEU!");
            }
        }


    }
}