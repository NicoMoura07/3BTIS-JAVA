import java.util.Scanner;

public class EX2 {
    public static void main(String[] args) {

        Scanner pergunta = new Scanner(System.in);

        String marca;
        double cilindro;
        String mudanca;
        int id = 6;

        do {
            System.out.print("Insira a marca do carro (ou escreva sair para terminar o programa): ");
            marca = pergunta.nextLine();

            if (marca.equalsIgnoreCase("sair")) {
                break;
            }

            System.out.print("Insira a cilindrada do motor: ");
            cilindro = pergunta.nextDouble();
            pergunta.nextLine();

            do {
                System.out.print("As mudanças são automáticas? (Sim/Não): ");
                mudanca = pergunta.nextLine();
            } while (!mudanca.equalsIgnoreCase("Sim") && !mudanca.equalsIgnoreCase("Não"));

            System.out.println("\nDetalhes do carro:");
            if (marca.equalsIgnoreCase("Audi") || marca.equalsIgnoreCase("BMW")) {
                System.out.println("Carro Alemão");
            } else
                System.out.println("Outro fabricante");
            if (cilindro >= 2.0) {
                System.out.println("Motor potente");
            } else
                System.out.println("Motor moderado");
            if (mudanca.equalsIgnoreCase("Sim")){
                System.out.println("Caixa automática");
            } else
                System.out.println("Caixa manual");

            id = 5;

            System.out.println("O número de identificação deste carro é o número: " + id);
            System.out.println();

        }while (!marca.equalsIgnoreCase("sair"));

        System.out.println("Programa terminado.");

        pergunta.close();
    }
}