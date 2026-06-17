public class C_ExemploVetor {
    public static void main(String[] args) {
        int[] numeros = {10, 20, 30};

        // não existem dez elementos nesse vetor... vai dar erro
        for(int i = 0; i < 10; i++){
            System.out.println(i + " -> " + numeros[i]);
        }

        // nunca vai chegar aqui
        System.out.println("Esses são os elementos do nosso vetor!");
    }
}