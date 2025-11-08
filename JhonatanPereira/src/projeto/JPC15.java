package projeto;

import java.util.Scanner;

public class JPC15 {

    public static void main(String[] args) {
        System.out.println("************************************");
        System.out.println("*Aluno: Jhonatan Pereira - RA: 0024233*");
        System.out.println("*Classe JPC15 - Fatorial de um número*");
        System.out.println("************************************");
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número inteiro: ");
        int num = sc.nextInt();
        
        long fatorial = 1; 
        
        for (int i = 1; i <= num; i++) {
            fatorial *= i; 
        }
        
        System.out.println("------------------------------------");
        System.out.println("O fatorial de " + num + " é: " + fatorial);
        
        sc.close();
    }
}
