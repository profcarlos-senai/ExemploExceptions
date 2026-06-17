public class E_MultiplosCatch {
    public static void main(String[] args) {
        String texto = "abc";

        try {
            int numero = Integer.parseInt(texto);

            int resultado = 10 / numero;

            System.out.println(resultado);
        }
        catch (NumberFormatException e) {
            System.out.println("Texto inválido para conversão.");
        }
        catch (ArithmeticException e) {
            System.out.println("Divisão por zero.");
        }
    }
}