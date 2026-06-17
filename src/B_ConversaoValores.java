import java.util.Scanner;

public class B_ConversaoValores {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // cause o erro digitando letras em vez de numeros
        System.out.print("Digite um número (sqn): ");
        String texto = input.nextLine();

        // se tiver letras dá erro aqui
        int numero = Integer.parseInt(texto);

        // se der erro nunca chega aqui
        System.out.println("Você digitou "+numero);
    }
}