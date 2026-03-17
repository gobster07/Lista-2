
/**
 * 5. Uma casa de espetáculos teatrais precisa de um programa que calcula o valor do
ingresso. Faça um programa que leia o custo total do espetáculo (esse valor total é a soma
dos gastos com: elenco, técnicos, local da apresentação, ...) e o número de poltronas
existentes no teatro. O programa deve solicitar ainda ao usuário: percentual de lucro
desejado, percentual mínimo de ocupação esperado (das poltronas do teatro) em cada
espetáculo e quantidade de espetáculos que será realizada. Com base nesses dados, o
programadeve calcular e escreverovalordoingresso.
 */
import java.util.Scanner;
public class exe5
{
   public static void main(String args[]){
       Scanner in = new Scanner(System.in);
       
       double rost, tec, rent, nP, pL, pO, vI, conc;
       double custo, poltronas, faturamento;
       
       System.out.println("Qual o custo de elenco?");
       rost = in.nextDouble();
       System.out.println("Qual o custo de tecnicos?");
       tec = in.nextDouble();
       System.out.println("Qual o custo de local?");
       rent = in.nextDouble();
       System.out.println("Qual o numero de poltronas?");
       nP = in.nextDouble();
       System.out.println("Qual o percentual de lucro?");
       pL = in.nextDouble();
       pL = pL/100.0;
       System.out.println("Qual a porcentagem minima de poltronas ocupadas?");
       pO = in.nextDouble();
       pO = pO/100.0;
       System.out.println("Qual o numero de espetaculos?");
       conc = in.nextDouble();
       
       poltronas = nP * pO;
       
       custo = (rost + tec + rent) * conc;
       
       faturamento = (custo/poltronas);
       
       vI = ((faturamento*(pL + 1))/conc);
       System.out.println("Valor do ingresso = " + vI);
    }
}