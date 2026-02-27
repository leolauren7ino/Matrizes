import java.text.DecimalFormat;
import java.util.Scanner;

public class Exercício04 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        DecimalFormat fMoeda = new DecimalFormat("R$ ###0.00");

        double[][] precos = new double[12][5];
        char [] produtos = new char[]{'A','B','C','D','E','F','G','H','I','J','K','L','M'};
        String [] lojas = new String[]{"Loja A","Loja B","Loja C", "Loja D","Loja E"};
        double maiorPreco=0,menorPreco=0;
        int maiorProd=0, menorProd=0, maiorLoja=0,menorLoja=0;

        //Carregar Matriz

        for (int p = 0; p < 12; p++) {
            System.out.println(produtos[p]);
            for (int l = 0; l < 5; l++) {
                System.out.println("Informe o preço na "+lojas[l]+":");
                precos[p][l]=(double)(Math.random()*200);

                //VERIFICAR MAIOR E MENOR PREÇO
                if (p==0 && l==0) {
                    menorPreco = precos[p][l];
                    menorLoja = l;
                    maiorProd = p;
                }else if (precos[p][l]<menorPreco){
                    menorPreco = precos[p][l];
                    menorLoja = l;
                    maiorProd = p;
                }
                if (precos[p][l]>maiorPreco){
                    maiorPreco=precos[p][l];
                    maiorProd=p;
                    menorProd=l;
                }


            }
        }//for
        System.out.println();
        System.out.println("Produto mais barato:"+produtos[menorProd]);
        System.out.println("Loja:"+lojas[menorLoja]);
        System.out.println("Preço:"+fMoeda.format(menorPreco));
        System.out.println("Produto mais caro:"+produtos[maiorProd]);
        System.out.println("Loja:"+lojas[maiorLoja]);
        System.out.println("Preço:"+fMoeda.format(maiorPreco));

    }
}
