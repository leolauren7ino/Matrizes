import java.util.Scanner;

public class Exemplo02_Vetor {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int[][] numeros = new int[4][4];
        int[] somaLinha = new int[4];
        int totalGeral=0;

        for (int i = 0; i < 4; i++) {
            somaLinha[i]=0;
            for (int j = 0; j < 4; j++) {
                System.out.println("Digite o valor ["+i+","+j+"]:");
                numeros[i][j]= entrada.nextInt();
                somaLinha[i]+=numeros[i][j];
            }//for j
            System.out.println("Soma da linha:"+somaLinha[i]);
            totalGeral+=somaLinha[i];
        }
        System.out.println("Total geral:"+totalGeral);
        for (int i = 0; i < 4; i++) {
            System.out.println("Soma linha "+i+":"+somaLinha[i]);
        }
    }

}
