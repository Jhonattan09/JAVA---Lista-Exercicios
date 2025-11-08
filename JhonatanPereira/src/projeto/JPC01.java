package projeto;

import java.util.Scanner;

public class JPC01 {

    public static void main(String[] args) {
        System.out.println("************************************");
        System.out.println("*Aluno: Jhonatan Pereira - RA: 0024233*");
        System.out.println("*Classe JPC01 - Número positivo ou negativo*");
        System.out.println("************************************");
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número: ");
        double num = sc.nextDouble();

        if (num > 0)
            System.out.println("Positivo");
        else if (num < 0)
            System.out.println("Negativo");
        else
            System.out.println("Zero");

        sc.close();
    }

}
