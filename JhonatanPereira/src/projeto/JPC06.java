package projeto;

import java.util.Scanner;

public class JPC06 {

    public static void main(String[] args) {
        System.out.println("************************************");
        System.out.println("*Aluno: Jhonatan Pereira - RA: 0024233*");
        System.out.println("*Classe JPC06 - Múltiplo de 3 e/ou 5*");
        System.out.println("************************************");
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número inteiro: ");
        int num = sc.nextInt();
        
        if (num % 3 == 0 && num % 5 == 0)
            System.out.println("O número " + num + " é múltiplo de 3 e de 5.");
        else if (num % 3 == 0)
            System.out.println("O número " + num + " é múltiplo de 3.");
        else if (num % 5 == 0)
            System.out.println("O número " + num + " é múltiplo de 5.");
        else
            System.out.println("O número " + num + " não é múltiplo de 3 nem de 5.");
        
        sc.close();
    }
}

