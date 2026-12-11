public class Ex3 {
    public static void main(String[] args) {

      double[] notas = {8.5, 9.0, 7.5, 10.0};
      double soma = 0;
      double media = 0;

      for (int i = 0; i < notas.length; i++) {
          System.out.println("Nota " + (i + 1) + ": " + notas[i]);
          soma += notas[i];
      }

      media = soma / notas.length;
      System.out.println("Soma das notas: " + soma);
      System.out.println("Média das notas: " + media);
      
    }
}