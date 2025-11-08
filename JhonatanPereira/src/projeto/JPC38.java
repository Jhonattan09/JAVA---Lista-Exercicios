package projeto;

import java.util.Scanner;

public class JPC38 {

    public static void main(String[] args) {
        System.out.println("************************************");
        System.out.println("*Aluno: Jhonatan Pereira - RA: 0024233*");
        System.out.println("*Classe JPC38 - Confirmar saída com 's' (Do...While)*");
        System.out.println("************************************");

        Scanner sc = new Scanner(System.in);
        char opcao;

        do {
            System.out.println("\n--- MENU PRINCIPAL ---");
            System.out.println("1 - Exibir mensagem");
            System.out.println("2 - Outra opção");
            System.out.println("3 - Sair");
            System.out.print("Deseja sair? (s/n): ");
            opcao = sc.next().toLowerCase().charAt(0);
        } while (opcao != 's');

        System.out.println("Programa encerrado. Até logo!");
        sc.close();
    }
}
