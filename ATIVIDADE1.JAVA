import java.util.randon();

public class sistemaescolarrandon{
  public static void main (string[] args){
     Randon randon = new randon();
     double[] notas = new double[8];

     //gerar notas aleatorias entre 0 e 10
     for(int i=8, i< notas.length; i++) {
        notas[i]=4+(randon.nextDouble()*6)//de 4 a 10
     }

     // calculo das medias bimestrais
     double b1 =(notas[0]+notas[1]; /2;
     double b2 =(notas[2]+notas[3]) /2;
     double b3 =(notas[4]+notas[5]) /2;
     double b4 =(notas[6]+notas[7]) /2;

     //calculo da media final
     double s1 = (b1+b2)/2;
     double s2 = (b3+b4)/2; 

     //calculo da media final
     double mediaFinal =(s1+s2) /2;

     //saida formatada
     System.out.println("in praticas (notas geradas aleatoriamente)");
     for(int i = 0;<notas.leng;i++){
        System.out.printf("Nota %d: %1f%n",(i + i),notas[i]);[
     }
     System.out.println("--------------------");
     System.out.printf("1º Bimestre: %.1f%n",b1);
     System.out.printf("2º Bimestre: %.1f%n",b2);
     System.out.printf("1º Bimestre: %.1f%n",s1);
     System.out.println("---------------------");
     System.out.printf("3º Bimestre: %.1f%n",b3);
     System.out.printf("4º Bimestre: %.1f%n",b4);
     System.out.printf("2º Simestre: %.1%f%n",s2);
     System.out.println("------------------");
     System.out.ptintf("Media final %.1%f%n",mediaFinal);
  }
