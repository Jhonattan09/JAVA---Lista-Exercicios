package projeto;

import java.util.Scanner;

public class JPC09 {

    public static void main(String[] args) {
        System.out.println("************************************");
        System.out.println("*Aluno: Jhonatan Pereira - RA: 0024233*");
        System.out.println("*Classe JPC09 - Ordem crescente (três números)*");
        System.out.println("************************************");
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Digite o primeiro número: ");
        double a = sc.nextDouble();
        
        System.out.print("Digite o segundo número: ");
        double b = sc.nextDouble();
        
        System.out.print("Digite o terceiro número: ");
        double c = sc.nextDouble();
        
        double menor, meio, maior;
        
        // Verifica o menor
        if (a <= b && a <= c) {
            menor = a;
            if (b <= c) {
                meio = b;
                maior = c;
            } else {
                meio = c;
                maior = b;
            }
        } else if (b <= a && b <= c) {
            menor = b;
            if (a <= c) {
                meio = a;
                maior = c;
            } else {
                meio = c;
                maior = a;
            }
        } else {
            menor = c;
            if (a <= b) {
                meio = a;
                maior = b;
            } else {
                meio = b;
                maior = a;
            }
        }
        
        System.out.println("------------------------------------");
        System.out.println("Ordem crescente: " + menor + " - " + meio + " - " + maior);
        
        sc.close();
    }
}
