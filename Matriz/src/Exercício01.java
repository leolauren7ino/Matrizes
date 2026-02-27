import java.util.Scanner;

public class Exercício01 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int[][] numeros = new int [4][5];

        for (int c = 0; c < 4; c++) {
            System.out.println("");
            System.out.println("Digite o código do "+(c+1)+" cliente:");
            numeros[c][0]= entrada.nextInt();
            System.out.println("Digite a quantidade de milhagens:");
            numeros[c][1]= entrada.nextInt();
            System.out.println("Digite a categoria:");
            numeros[c][2]= entrada.nextInt();
            while (numeros[c][2] !=1 && numeros[c][2] != 2 && numeros [c][2]!=3) {
                System.out.println("Digite uma categoria válida(1/2/3):");
                numeros[c][2]= entrada.nextInt();

            }
            if (numeros[c][2]==1){
                numeros[c][3]=1000;
            } else if (numeros[c][2] == 2) {
                numeros[c][3]=5000;
            }else {
                numeros[c][3]=0;
            }
            numeros[c][4]=numeros[c][1] + numeros[c][3];

            System.out.println("");
        }//Fecha for
        for (int c = 0; c < 4; c++) {
            System.out.println("");
            System.out.println("Listagem");
            System.out.println("");

            System.out.println("Código do cliente:"+numeros[c][0]+" - Quant.Milhagem: "+ numeros[c][1] + " Categoria:"+
                    numeros[c][2]+" Bônus:"+numeros[c][3]+" Milhagem atual:"+numeros[c][4]);
        }

    }
}
