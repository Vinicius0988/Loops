import java.util.Scanner;

public class Senha {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int senha = 4444;
        int tentativa = 0;

        while (tentativa < 3) {

           System.out.println("Digite a senha: ");
           int senhaDigitada = sc.nextInt();

           if (senhaDigitada==senha) {
            System.out.println("Login efetuado com sucesso");
           }else {
            System.out.println("Senha incorreta, digite novamente.");
            tentativa++;
           }

        }
        System.out.println("Tentativas esgotadas!!!");
        sc.close();
    }
}
