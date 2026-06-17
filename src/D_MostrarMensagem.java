public class D_MostrarMensagem {
    public static void main(String[] args) {
        try {
            int resultado = 10 / 0;
        } catch (ArithmeticException e) {
            // a variável "e" contém dados do erro interceptado
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
