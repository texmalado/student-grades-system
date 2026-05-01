import java.util.Scanner;

public class App {

    public static void exibirNotas(double[] notas){
        System.out.println("--- Notas Cadastradas ---");

        for (int i = 0; i < notas.length; i++) {
            System.out.println("Notas do aluno " + (i + 1) + ": " + notas[i]);
        }
    }

    public static double calcularMedia(double[] notas) {
        double soma = 0;

        for (int i = 0; i < notas.length; i++) {
            soma += notas[i];
        }

        return soma / notas.length;
    }

    public static double maiorNota(double[] notas) {
        double maior = notas[0];

        for (int i = 0; i < notas.length; i++) {
            if (notas[i] > maior) {
                maior = notas[i];
            }
        }

        return maior;
    }

    public static double menorNota(double[] notas) {
        double menor = notas[0];

        for (int i = 0; i < notas.length; i++) {
            if (notas[i] < menor) {
                menor = notas[i];
            }
        }

        return menor;
    }

    public static int contarAprovados(double[] notas) {
        int aprovados = 0;

        for (int i = 0; i < notas.length; i++) {
            if (notas[i] >= 6) {
                aprovados++;
            }
        }

        return aprovados;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double[] notas = new double[5];
        int opcao;
        boolean cadastrado = false;

        do {
            System.out.print("\n=== Sistema de Notas ===\n\n1 - Cadastrar notas\n2 - Exibir notas\n3 - Calcular média\n4 - Maior nota\n5 - Menor nota\n6 - Contar aprovados\n0 - Sair\n");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();

            switch (opcao) {

                case 1:
                    if (cadastrado == true) {
                        System.out.println("Já cadastrou as notas!");
                    } else {
                        for (int i = 0; i < notas.length; i++) {

                            do {
                                System.out.print("Digite a nota do aluno " + (i + 1) + " (0 a 10): ");

                                if (!scanner.hasNextDouble()) {
                                    System.out.println("Digite apenas números!");
                                    scanner.next();
                                    notas[i] = -1;
                                } else {
                                    notas[i] = scanner.nextDouble();

                                    if (notas[i] < 0 || notas[i] > 10) {
                                        System.out.println("Nota inválida! Digite entre 0 e 10.");
                                    }
                                }

                            } while (notas[i] < 0 || notas[i] > 10);
                        }
                        cadastrado = true;
                    }
                    break;

                case 2:
                    if (!cadastrado) {
                        System.out.println("Cadastre as notas primeiro!");
                    } else {
                        exibirNotas(notas);
                    }
                    break;

                case 3:
                    if (!cadastrado) {
                        System.out.println("Cadastre as notas primeiro!");
                    } else {
                        System.out.printf("Média: %.2f", calcularMedia(notas));
                    }
                    break;

                case 4:
                    if (!cadastrado) {
                        System.out.println("Cadastre as notas primeiro!");
                    } else {
                        System.out.printf("Maior nota: %.2f", maiorNota(notas));
                    }
                    break;

                case 5:
                    if (!cadastrado) {
                        System.out.println("Cadastre as notas primeiro!");
                    } else {
                        System.out.printf("Menor nota: %.2f", menorNota(notas));
                    }
                    break;

                case 6:
                    if (!cadastrado) {
                        System.out.println("Cadastre as notas primeiro!");
                    } else {
                        System.out.printf("Aprovados: %d", contarAprovados(notas));
                    }
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        System.out.println("Encerrando. Até logo!");
        scanner.close();
    }
}