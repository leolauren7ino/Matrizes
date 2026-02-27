import java.util.Scanner;

public class Exemplo02_B {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int[][] numeros = new int[4][4];
        int somaLinha = 0, somaColuna = 0;

        //carregar
        for (int i = 0; i < 4; i++) {//for que congela
            for (int j = 0; j < 4; j++) {//for que movimenta
                System.out.println("Digite o elemento ["+i+","+j+"]:");
                numeros[i][j]= entrada.nextInt();
            }

        }
        //operações
        //Sempre o primeiro for congela e o segundo movimenta, ou seja:
        // Se voce inverter a ordem das matrizes, colocar primeiro I e depois J, você trava a linha e movimenta a coluna
        // Se voce inverter a ordem das matrizes, colocar primeiro J e depois I, você trava a coluna e movimenta a linha
        for (int i = 0; i < 4; i++) {
            somaLinha=0;
            somaColuna=0;
            for (int j = 0; j < 4; j++) {
                somaLinha+=numeros[i][j];//i congela a linha e o j movimenta as colunas
                somaColuna+=numeros[j][i];//j movimenta as linhas e o i congela a coluna
            }
            System.out.println("Soma da linha"+i+":"+somaLinha);
        }
    }
}
