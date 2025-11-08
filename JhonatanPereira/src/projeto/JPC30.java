package projeto;

import java.util.Scanner;

public class JPC30 {

    public static void main(String[] args) {
        System.out.println("************************************");
        System.out.println("*Aluno: Jhonatan Pereira - RA: 0024233*");
        System.out.println("*Classe JPC30 - Menu até escolher sair*");
        System.out.println("************************************");

        Scanner sc = new Scanner(System.in);
        int opcao = 0;

        while (opcao != 4) {
            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("1 - Dizer Olá");
            System.out.println("2 - Mostrar Data");
            System.out.println("3 - Mostrar um número aleatório");
            System.out.println("4 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("Olá, usuário!");
                    break;
                case 2:
                    System.out.println("Data atual: " + java.time.LocalDate.now());
                    break;
                case 3:
                    int aleatorio = (int) (Math.random() * 100);
                    System.out.println("Número aleatório: " + aleatorio);
                    break;
                case 4:
                    System.out.println("Saindo do programa... Até logo!");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
        }

        sc.close();
    }
}
