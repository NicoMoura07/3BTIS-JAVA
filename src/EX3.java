import java.util.Scanner;

public class EX3 {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);


            int marca;
            int mudanca;
            int escolha;
            int numero = 124;
            double cilindro;
            String carro = "";
            int sair;

            do {
                System.out.println("Qual a marca do carro?");
                System.out.println("1-Audi");
                System.out.println("2-BMW");
                System.out.println("3-Outro");
                marca = scanner.nextInt();

                switch (marca) {
                    case 1:
                        System.out.println("Quantas cilindradas tem o carro?");
                        cilindro = scanner.nextDouble();

                        System.out.println("Quais são as mudanças?");
                        System.out.println("1-Automáticas");
                        System.out.println("2-Manual");
                        mudanca = scanner.nextInt();

                        System.out.println("NºIdentificação: " + numero);
                        System.out.println("Deseja alterar?");
                        System.out.println("1-Sim");
                        System.out.println("2-Não");
                        escolha = scanner.nextInt();

                        if (escolha == 1) {
                            System.out.println("Insira o NºIdentificação:");
                            numero = scanner.nextInt();
                        }

                        break;

                    case 2:
                        System.out.println("Quantas cilindradas tem o carro?");
                        cilindro = scanner.nextDouble();

                        System.out.println("Quais são as mudanças?");
                        System.out.println("1-Automáticas");
                        System.out.println("2-Manual");
                        mudanca = scanner.nextInt();

                        System.out.println("NºIdentificação: " + numero);
                        System.out.println("Quer alterar?");
                        System.out.println("1-Sim");
                        System.out.println("2-Não");
                        escolha = scanner.nextInt();

                        if (escolha == 1) {
                            System.out.println("Escreve o NºIdentificação:");
                            numero = scanner.nextInt();
                        }

                        break;

                    default:
                        System.out.println("Qual a marca do teu carro?");
                        scanner.nextLine();
                        carro = scanner.nextLine();

                        System.out.println("Quantas cilindradas tem o teu carro?");
                        cilindro = scanner.nextDouble();

                        System.out.println("Quais as tuas mudanças?");
                        System.out.println("1-Automáticas");
                        System.out.println("2-Manual");
                        mudanca = scanner.nextInt();

                        System.out.println("NºIdentificação: " + numero);
                        System.out.println("Quer alterar?");
                        System.out.println("1-Sim");
                        System.out.println("2-Não");
                        escolha = scanner.nextInt();

                        if (escolha == 1) {
                            System.out.println("Escreve o NºIdentificação:");
                            numero = scanner.nextInt();
                        }

                        break;
                }

                System.out.println("\n\nInformações:");
                if (marca == 1){
                    System.out.println("O teu carro é um Audi e é um carro alemão");
                }else if (marca == 2) {
                    System.out.println("O teu carro é um BMW e é um carro alemão");
                }else {
                    System.out.println("O teu carro é um " + carro);
                }
                if (cilindro >= 2000){
                    System.out.println("Motor potente");
                }else {
                    System.out.println("Motor moderado");
                }
                if (mudanca == 1){
                    System.out.println("Caixa automatica");
                }else {
                    System.out.println("Caixa manual");
                }
                System.out.println("NºIdentificação: " + numero);

                System.out.println("\nPara sair do programa, escreva (sair)");
                scanner.nextLine();
                String fp = scanner.nextLine();

                if (fp.equalsIgnoreCase("sair")) {
                    sair = 0;
                } else {
                    sair = 1;
                }
            } while(sair==1);
            System.out.println("Obrigado, até a próxima");
        }
}
