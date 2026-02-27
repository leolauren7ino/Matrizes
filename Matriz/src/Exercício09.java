import java.text.DecimalFormat;
import java.util.Scanner;

public class Exercício09 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        DecimalFormat fPorc = new DecimalFormat("##0%");

        double[][] mes1 = new double[3][3];
        double[][] mes2 = new double[3][3];
        double[][] bimestre = new double[3][4];

        double[] somaProduto = new double[3];
        double[] somaLoja = new double[3];
        double[] porcLoja = new double[3];
        String[] produtos = new String[3];
        String[] lojas = new String[3];

        double somaMatriz = 0, maiorProd = 0, menorLoja = 0;
        int indProdMaior = 0, indMenorLoja = 0;
        int contador = 0;


        System.out.println("Mês 1");
        for (int p = 0; p < 3; p++) {
            for (int l = 0; l < 3; l++) {
                System.out.println("Produto " + (p + 1) + " - Loja " + (l + 1) + ":");
                mes1[p][l] = 10;
            }
        }

        System.out.println("Mês 2");
        for (int p = 0; p < 3; p++) {
            for (int l = 0; l < 3; l++) {
                System.out.println("Produto " + (p + 1) + " - Loja " + (l + 1) + ":");
                mes2[p][l] = entrada.nextDouble();
            }
        }

        //A
        for (int p = 0; p < 3; p++) {
            for (int l = 0; l < 3; l++) {
                    bimestre[p][l]+=mes1[p][l]+mes2[p][l];
                    somaMatriz+=bimestre[p][l];
                }

        }


        for (int p = 0; p < 3; p++) {
            System.out.println("Meta de vendas do produto " + (p+1));
            bimestre[p][3] = entrada.nextDouble();
        }

        //B
        System.out.println();
        System.out.println("Porcentagem por LOJA:");
        for (int l = 0; l < 3; l++) {
            for (int p = 0; p < 3; p++) {
                somaLoja[l]+=bimestre[p][l];
            }
            porcLoja[l]=somaLoja[l]/somaMatriz;
            System.out.println("Porcentagem de vendas loja "+(l+1)+":"+fPorc.format(porcLoja[l]));
        }

        //C
        System.out.println();
        System.out.println("Produto com a melhor saída");
        for (int p = 0; p < 3; p++) {
            for (int l = 0; l < 3; l++) {
                somaProduto[p]+=bimestre[p][l];
            }
            if (somaProduto[p]>maiorProd){
                maiorProd=somaProduto[p];
                indProdMaior=p;
            }
        }
        System.out.println("Produto "+(indProdMaior+1)+" - "+maiorProd);

        //D
        System.out.println();
        System.out.println("A loja com menor venda no bimestre");
        for (int l = 0; l < 3; l++) {
            if (l==0){
                menorLoja=somaLoja[l];
                indMenorLoja=l;
            } else if (somaLoja[l] < menorLoja) {
                menorLoja=somaLoja[l];
                indMenorLoja=l;
            }

        }
        System.out.println("A loja "+(indMenorLoja+1)+" com o total de "+menorLoja+" tem a menor venda no bimestre");

        //E
        System.out.println();
        System.out.println("Quantos produtos atingiram a meta no bimestre");
        for (int p = 0; p < 3; p++) {
            if (somaProduto[p]>=bimestre[p][3]){
                contador++;
            }
        }
        System.out.println("Quantidade de produtos que atingiram a meta:"+contador);


    }
}