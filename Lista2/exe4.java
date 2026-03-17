
/**
 * 4. Uma empresa de bolinhas de gude precisa de um programa que calcula a quantidade
de caixas necessárias para embalar as bolinhas. A empresa trabalha com caixas cuja
capacidade é de 100 bolinhas. Faça um programa que leia a quantidade de bolinhas, calcule
e escreva a quantidade de caixas necessárias para embalar as bolinhas.
 */
import java.util.Scanner;
public class exe4
{
   public static void main(String args[]){
       Scanner in = new Scanner(System.in);
       
       int ball, box, boxR;
       
       System.out.println("Quantas bolinhas há ?");
       ball = in.nextInt();
       
       box = ball/100;
       
       boxR = Math.min(1,ball%100);
       
       System.out.println("São necessarias " + (box + boxR) + " caixas");
    }
}