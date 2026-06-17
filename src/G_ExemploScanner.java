import java.util.InputMismatchException;
import java.util.Scanner;

public class G_ExemploScanner {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Digite sua idade (ou letras pra ver o erro): ");
            int idade = scanner.nextInt();

            System.out.println("Você tem " + idade + " anos.");
        }
        catch (InputMismatchException e) {
            System.out.println("Você deve digitar um número inteiro.");
        }

        scanner.close();
    }
}