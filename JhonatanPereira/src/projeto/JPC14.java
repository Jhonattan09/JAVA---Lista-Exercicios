package projeto;

public class JPC14 {

    public static void main(String[] args) {
        System.out.println("************************************");
        System.out.println("*Aluno: Jhonatan Pereira - RA: 0024233*");
        System.out.println("*Classe JPC14 - Números pares de 0 a 50*");
        System.out.println("************************************");
        
        System.out.println("Números pares de 0 a 50:");
        
        for (int i = 0; i <= 50; i++) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }
    }
}
