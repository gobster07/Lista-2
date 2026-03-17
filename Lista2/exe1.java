
/**
 * 1. Implemente umprograma que leia o horário de umevento qualquer ocorrido durante o
dia. Considerando que o horário é representado emhora, minuto e segundo, o programa
deve:
(a) converter esse horário para segundos e escrever tal informação na tela.
(b) escrever na tela quantos segundos faltam para o dia acabar.
 */
import java.util.Scanner;
public class exe1
{
  public static void main(String args[]){
      Scanner in = new Scanner(System.in);
      
      int hour, min, s ,resT, resR;
      
      System.out.print("Que hora começa? ");
      hour = in.nextInt();
      System.out.print("Que minuto começa? ");
      min = in.nextInt();
      System.out.print("Que segundo começa? ");
      s = in.nextInt();
      
      resT = (hour * 3600) + (min * 60) + s;
      
      System.out.print("tempo em segundos = " + resT);
      
      resR = (24*3600) - resT;
      
      System.out.println("Restam "+ resR + " segundos");
    }
}