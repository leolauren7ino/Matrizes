import java.util.Scanner;

public class Exercício08 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);


        double[][] produtos = new double[5][3];
        double[] somaArmazem = new double[4];
        double maiorProd2 = 0, indProd2=0, menorArm = 0,indArmMenor=0;
        double[] somaProd = new double[3];
        double[] custoProd = new double[3];
        double[] custoArm = new double[4];

        for (int l = 0; l < 4; l++) {
            System.out.println("--- Estoque no armazém ( " + (l + 1) + " ) ---");
            for (int c = 0; c < 3; c++) {
                System.out.println("Informe a quantidade em estoque do Produto ( " + (c + 1) + " ) :");
                produtos[l][c] = entrada.nextDouble();
            }
        }

        System.out.println("------------- CUSTO DE CADA PRODUTO ----------");
        for (int c = 0; c < 3; c++) {
            System.out.println("Digite o custo do produto ( " +(c+1)+" ) :");
            produtos[4][c] = entrada.nextDouble();
        }

        for (int l = 0; l < 4; l++) {
            for (int c = 0; c < 3; c++) {
                somaArmazem[l]+=produtos[l][c];
            }
            System.out.println("-------------QUANTIDADE DE ITENS EM CADA ARMÁZEM---------------");
            System.out.println("--- Estoque no armazém ( "+(l+1)+" ) :"+somaArmazem[l]);

        }

        for (int l = 0; l < 4; l++) {
            if (produtos[l][1]>maiorProd2){
                maiorProd2=produtos[l][1];
                indProd2=l;
            }
        }
        System.out.println("----------- ARMAZÉM COM MAIOR ESTOQUE DO PRODUTO 2 ------------");
        System.out.println("--- Armazém ( "+(indProd2+1)+" ) - Quantidade em estoque:"
                +maiorProd2);

        for (int l = 0; l < 4; l++) {
                if (l==0){
                    menorArm=somaArmazem[l];
                    indArmMenor=l;
                }else if (produtos[l][1]<menorArm){
                    menorArm=produtos[l][1];
                    indArmMenor=l;
                }
            }
            System.out.println();
            System.out.println("----------- ARMAZÉM COM MENOR ESTOQUE DO PRODUTO ------------");
            System.out.println("Menor Armazém "+(indArmMenor+1)+" - qtd:"+ menorArm );

        for (int pro = 0; pro < 3; pro++) {
            for (int arm = 0; arm < 4; arm++) {
                somaProd[pro] += produtos[arm][pro];
            }
            custoProd[pro] = somaProd[pro] * produtos[4][pro];
            System.out.println("Custo total do produto "+(pro+1)+":"+custoProd[pro]);
        }

        System.out.println("------------------CUSTO TOTAL DE CADA ARMAZÉM-----------");
        for (int arm = 0; arm < 4; arm++) {
            for (int pro = 0; pro < 3; pro++) {
                custoArm[arm]+=produtos[arm][pro] * produtos[4][pro];
            }
            System.out.println("Custo no Armazém "+(arm+1)+":"+custoArm[arm]);
        }

    }
}





