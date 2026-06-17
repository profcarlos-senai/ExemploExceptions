public class F_Finally {
    public static void main(String[] args) {
        try {
            System.out.println("Executando o bloco try...");
            // altere o zero pra outra coisa pra ver o que acontece quando não dá erro
            int resultado = 10 / 0;
            // nunca chega aqui se dá erro
            System.out.println("Resultado: " + resultado);
        }
        catch (ArithmeticException e) {
            System.out.println("Erro de divisão: " + e.getMessage());
        }
        finally {
            // sempre chega aqui
            System.out.println("Bloco finally executado.");
        }
    }
}