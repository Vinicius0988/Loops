public class NumeroPrimo {
    public static void main(String[] args) {
        int numero  = 22;

        for (int i=2; i<numero;i++) {
            if (numero%i==0) {
                System.out.println("não é primo");
                break;
            }else {
                System.out.println("O numero é primo");
                break;
            }
        }
    }
}
