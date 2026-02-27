import java.util.Scanner;

public class Exemplo01 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        //VETOR
        //double[] numeros = new double[5]
        //MATRIZ
        double[][] numeros = new double[3][3];

        for (int linha = 0; linha < 3; linha++) {//congela
            for (int coluna = 0; coluna < 3; coluna++) {
                System.out.println("Digite o elemento da matriz - linha " + linha +" - Coluna " + coluna+":");
                numeros[linha][coluna]= entrada.nextDouble();
            }

        }
        //EXIBIR MATRIZ
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.println("Matriz["+i+","+j+"]"+numeros[i][j]);
            }

        }
        //EXIBIR FORMATO MATRIZ
        for (int linha = 0; linha < 3; linha++) {
            for (int coluna = 0; coluna < 3; coluna++) {
                System.out.print(numeros[linha][coluna]+"\t");
            }
            //cai para linha de baixo
            System.out.println();
        }


    }
}
