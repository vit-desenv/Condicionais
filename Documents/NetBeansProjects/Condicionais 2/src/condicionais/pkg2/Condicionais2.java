
package condicionais.pkg2;

import java.util.Scanner;


public class Condicionais2 {

   
    public static void main(String[] args) {
        // Entrada de dados
        Scanner teclado = new Scanner(System.in);
        System.out.print("Digite a pimeira nota: ");
        float n1 = teclado.nextFloat();
         System.out.print("Digite a sugunda nota: ");
        float n2 = teclado.nextFloat();
        
        // Processamento
        float m = (n1 + n2/2);
        System.out.println("Sua média foi" + m);     
        if (m >= 7) {;
               System.out.println("Você foi aprovado");      
        } else {
              System.out.println("Você foi reprovado");     
        }    
         
    }
    
}
