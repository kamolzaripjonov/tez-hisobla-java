import java.util.Random;
import java.util.Scanner;

public class MathChallenge {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int correctAnswers = 0;
        for (int i = 0; i < 5; i++) {
            int a = random.nextInt(20) + 1;
            int b = random.nextInt(20) + 1;
            char op;
            int result;

            switch (random.nextInt(3)) {
                case 0:
                    op = '+';
                    result = a + b;
                    break;
                case 1:
                    op = '-';
                    result = a - b;
                    break;
                default:
                    op = '*';
                    result = a * b;
                    break;
            }

            System.out.print(a + " " + op + " " + b + " = ");
            int userAnswer = scanner.nextInt();

            if (userAnswer == result) {
                System.out.println("✅ To‘g‘ri!");
                correctAnswers++;
            } else {
                System.out.println("❌ Noto‘g‘ri! Javob: " + result);
            }
        }
        System.out.println("Umumiy natija: " + correctAnswers + " ta to‘g‘ri javob!");
    }
}

