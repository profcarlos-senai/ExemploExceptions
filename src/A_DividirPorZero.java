import java.util.Scanner;

public class A_DividirPorZero {
    public static void main(String[] args) {
        // exercício: intercepte o erro de divisão por zero
        // e avise o usuário que deu erro

        // cause o erro digitando zero no B
        Scanner input = new Scanner(System.in);
        System.out.print("Digite um numero (A):");
        int a =  input.nextInt();
        System.out.print("Digite outro numero (B):");
        int b =  input.nextInt();
        System.out.print("Resultado de A/B: ");

        // vai dar erro
        int c = a/b;

        // nunca vai chegar aqui
        System.out.printf("%d\n", c);
    }
}
