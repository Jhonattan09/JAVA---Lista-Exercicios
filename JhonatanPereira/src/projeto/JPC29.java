package projeto;

import java.util.Scanner;

public class JPC29 {

    public static void main(String[] args) {
        System.out.println("************************************");
        System.out.println("*Aluno: Jhonatan Pereira - RA: 0024233*");
        System.out.println("*Classe JPC29 - Contar dígitos de um número positivo*");
        System.out.println("************************************");

        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número positivo: ");
        int num = sc.nextInt();

        if (num <= 0) {
            System.out.println("Número inválido! Digite um valor positivo.");
        } else {
            int contador = 0;
            while (num > 0) {
                num = num / 10; 
                contador++;
            }
            System.out.println("O número digitado tem " + contador + " dígitos.");
        }

        sc.close();
    }
}
