import java.util.Scanner;

public class Exemplo02 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int[][] numeros = new int[4][4];
        int somaLinha = 0, totalGeral=0;

        for (int i = 0; i < 4; i++) {
            somaLinha=0;
            for (int j = 0; j < 4; j++) {
                System.out.println("Digite o valor ["+i+","+j+"]:");
                numeros[i][j]= entrada.nextInt();
                somaLinha+=numeros[i][j];
            }//for j
            System.out.println("Soma da linha:"+somaLinha);
            totalGeral+=somaLinha;
        }
        System.out.println("Total geral:"+totalGeral);
    }
}
