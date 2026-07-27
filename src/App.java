public class App {
    public static void main(String[] args) throws Exception {
        double Alturachico = 1.50;
        double Alturajuca = 1.10;
        int anos = 0;

        while (Alturajuca < Alturachico) {
            Alturachico += 0.02;
            Alturajuca += 0.03;
            anos++;
        }
        System.out.println("Serão nescessarios " + anos + " anos para Juca passar Chico");

    }
}
