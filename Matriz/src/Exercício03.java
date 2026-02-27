import java.text.DecimalFormat;
import java.util.Random;
import java.util.Scanner;

public class Exercício03 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        DecimalFormat fMoeda = new DecimalFormat("R$ ###0.00");
        String[] lojas = new String[]{"A","B","C","D","E","F","G","H"};
        String[] produtos = new String[]{"W","X","Y","Z"};

        double[][] precos = new double[4][8];

        for (int l = 0; l <lojas.length; l++) {
            System.out.println("Informe o nome da loja "+(l+1)+":"+ lojas[l]);
        }

        for (int p = 0; p < produtos.length; p++) {
            System.out.println("Informe o nome do produto "+(p+1)+":"+produtos[p]);
        }

        System.out.println("---------------------------------------------------");
        System.out.println("-------------Preços dos produtos por loja----------");
        System.out.println("---------------------------------------------------");

        for (int p = 0; p < 4; p++) {
            for (int l = 0; l < 8; l++) {
                precos[p][l]=(double) (Math.random()*190);
                System.out.println("Preço do produto "+produtos[p]+" na loja "+ lojas[l]+": "+fMoeda.format(precos[p][l]));
            }
        }
        System.out.println("---------------------------------------------------------------------------");
        System.out.println("----------------------PRODUTOS QUE CUSTAM MENOS QUE R$120,00---------------");
        System.out.println("---------------------------------------------------------------------------");
        for (int p = 0; p < 4; p++) {
            System.out.println("----------Produto:"+produtos[p]);
            for (int l = 0; l < 8; l++) {
                if (precos[p][l]<=120){
                    System.out.println("------------Loja:"+lojas[l]+" Preço: "+fMoeda.format(precos[p][l]));
                }
            }
        }

    }
}
