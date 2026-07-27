public class Limites {
    public static void main(String[] args) {

        int limiteInferior = 3;
        int limiteSuperior = 12;
        int soma = 0;

        for (int i = limiteInferior; i < limiteSuperior; i++) {
            if (i % 2 == 0) {
                System.out.println(
                        "Os numeros do intervalo entre: " + limiteInferior + " e " + limiteSuperior + " São " + i);
                soma += i;
            }
        }
        System.out.println("A soma dos numeros é: " + soma);
    }
}
