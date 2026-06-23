import java.util.Scanner;

public class Main {

    public static int climbStairs(int n) {

        // Casos base
        if (n == 1) {
            return 1;
        }

        if (n == 2) {
            return 2;
        }

        // Chamada recursiva
        return climbStairs(n - 1) + climbStairs(n - 2);
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o número de degraus: ");
        int n = scanner.nextInt();

        System.out.println("Quantidade de maneiras: " + climbStairs(n));

        scanner.close();
    }
}