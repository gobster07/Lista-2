
/**
 * 2. Na ginástica olímpica, a nota de um atleta é a soma das notas de duas bancas de
árbitros: banca A e banca B. A nota da banca A é a nota de partida do atleta. A nota da
banca B é calculada da seguinte forma:
(a) 6 juízes atribuem notas ao atleta;
(b) a nota mais baixa e a mais alta são descartadas;
(c) é feita a média das notas restantes.
 */
import java.util.Scanner;
public class exe2
{
   public static void main(String args[]){
       Scanner in = new Scanner(System.in);
       
       double nA, n1, n2, n3, n4, n5, n6, nB, nF;
       double min,min2,min3,min4,min5;
       double max,max2,max3,max4,max5;
       
       System.out.println("Qual a nota A?");
       nA = in.nextDouble();
       System.out.println("Qual a nota 1?");
       n1 = in.nextDouble();
       System.out.println("Qual a nota 2?");
       n2 = in.nextDouble();
       System.out.println("Qual a nota 3?");
       n3 = in.nextDouble();
       System.out.println("Qual a nota 4?");
       n4 = in.nextDouble();
       System.out.println("Qual a nota 5?");
       n5 = in.nextDouble();
       System.out.println("Qual a nota 6?");
       n6 = in.nextDouble();
       
       min = Math.min(n1,n2);
       min2 = Math.min(min,n3);
       min3 = Math.min(min2,n4);
       min4 = Math.min(min3,n5);
       min5 = Math.min(min4,n6);
       
       max = Math.max(n1,n2);
       max2 = Math.max(max,n3);
       max3 = Math.max(max2,n4);
       max4 = Math.max(max3,n5);
       max5 = Math.max(max4,n6);
       
       nB = (n1 + n2 + n3 + n4 + n5 + n6 - min5 - max5) / 4;
       
       System.out.println("Nota B = " + nB);
       System.out.println("Nota Final = " + (nB + nA));
    }
}