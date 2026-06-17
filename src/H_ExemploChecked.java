import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class H_ExemploChecked {
    public static void main(String[] args) {
        try {
            // o nome do arquivo está errado - o certo é "dados.txt"
            File arquivo = new File("dados1.txt");

            Scanner leitor = new Scanner(arquivo);

            System.out.println("LISTA DE ALUNOS:");
            System.out.println("-".repeat(16));

            // lê o arquivo e imprime
            while (leitor.hasNext()) {
                System.out.println(leitor.nextLine());
            }

            leitor.close();
        }
        catch (FileNotFoundException e) {
            System.out.println("Arquivo não encontrado.");
        }
    }
}