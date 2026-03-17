
/**
* 3. Faça um programa que leia a capacidade (em litros) do tanque de um carro, o seu
consumo médio (km/litro) e a distância (em km) que esse carro precisa percorrer. O
programa deve calcular e escrever tantas vezes será necessário parar para abastecer para
que o carro consiga percorrer a distância informada.
 */
import java.util.Scanner;
public class exe3
{
    public static void main(String args[]){
        Scanner in = new Scanner(System.in);
        
        int cap, dis, cons, abs;
        
        System.out.println("Qual a capacidade ? ");
        cap = in.nextInt();
        System.out.println("Qual a distancia ? ");
        dis = in.nextInt();
        System.out.println("Qual o consumo em km/l ? ");
        cons = in.nextInt();
        
        abs = (dis%(cap*cons));
        
        System.out.println("Serão necessatios " + (abs + 1) + "Abastecimentos");
    }
}