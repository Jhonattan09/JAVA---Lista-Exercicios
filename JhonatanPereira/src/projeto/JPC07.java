package projeto;

import java.util.Scanner;

public class JPC07 {

    public static void main(String[] args) {
        System.out.println("************************************");
        System.out.println("*Aluno: Jhonatan Pereira - RA: 0024233*");
        System.out.println("*Classe JPC07 - Triângulo válido*");
        System.out.println("************************************");
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Digite o lado A: ");
        double a = sc.nextDouble();
        
        System.out.print("Digite o lado B: ");
        double b = sc.nextDouble();
        
        System.out.print("Digite o lado C: ");
        double c = sc.nextDouble();
        
        // Regra do triângulo: cada lado deve ser menor que a soma dos outros dois
        if (a < b + c && b < a + c && c < a + b) {
            System.out.println("Os lados formam um triângulo válido!");
            
            // Classificação do triângulo
            if (a == b && b == c)
                System.out.println("Tipo: Equilátero (todos os lados iguais)");
            else if (a == b || a == c || b == c)
                System.out.println("Tipo: Isósceles (dois lados iguais)");
            else
                System.out.println("Tipo: Escaleno (todos os lados diferentes)");
        } else {
            System.out.println("Os lados NÃO formam um triângulo válido!");
        }
        
        sc.close();
    }
}
