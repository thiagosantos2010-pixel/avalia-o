 import java.util.scanner;

 public class ConversaoTemperatura{
   public static void main (String[] args){
     Scanner entrada = new Scanner(systen.in);


 // entrada de dados
    System.out.println("digite a temperatura em celsius(°c)");
    
    // conversões
    double fahrenHeit=(celsius*9/5) +32;
    double kelvin= celsius+273.15;

    //saída formada
    System.out.println("\n---conversão de temperatura---");
    System.out.printf("Temperatura em celsius %.2f ºc\n",celsius);
    System.out.printf("Temperatura em Fahrenheit %.2f ºf\n",fahrenheit);
    System.out.printf("Temperatura em Kelvin %.2f ºk\n",kelvin);ed3 c

    entrada.close();
    }
}