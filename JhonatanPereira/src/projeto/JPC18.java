package projeto;

public class JPC18 {

    public static void main(String[] args) {
        System.out.println("************************************");
        System.out.println("*Aluno: Jhonatan Pereira - RA: 0024233*");
        System.out.println("*Classe JPC18 - Múltiplos de 3 entre 1 e 30*");
        System.out.println("************************************");
        
        System.out.println("Múltiplos de 3 entre 1 e 30:");
        
        for (int i = 1; i <= 30; i++) {
            if (i % 3 == 0) {
                System.out.println(i);
            }
        }
    }
}
