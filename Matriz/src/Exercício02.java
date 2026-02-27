import java.util.Scanner;

public class Exercício02 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int[][] numeros = new int [2][2];
        int maiorNumero = 0;


        for (int l = 0; l < 2; l++) {
            for (int c = 0; c < 2; c++) {
                System.out.print("Informe um número M"+"["+(l+1)+"]"+"["+(c+1)+"]=");
                numeros[l][c]= entrada.nextInt();

                if (numeros[l][c]>maiorNumero){
                    maiorNumero=numeros[l][c];
                }
            }
        }
        for (int l = 0; l < 2; l++) {
            for (int c = 0; c < 2; c++) {
                numeros[l][c]=numeros[l][c]*maiorNumero;
                System.out.println("Resultado - Matriz R"+"["+(l+1)+"]"+"["+(c+1)+"]="+numeros[l][c]);
            }
        }
    }
}
