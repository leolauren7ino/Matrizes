import java.text.DecimalFormat;
import java.util.Scanner;

public class Exercício06 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        DecimalFormat fMoeda = new DecimalFormat("R$ ###0.00");

        String [] produtos = new String[]{"Camisa","Blusa","Calça","Vestido","Meia"};
        double[] custo = new double[]{10,15,20,10,5};
        double[][] precos = new double[5][4];
        double[][] impostos = new double[5][4];

        double precoFinal = 0;

        for (int p = 0; p < produtos.length; p++) {
            System.out.println("Informe o nome do produto " + (p + 1) + ":" + produtos[p]);
            System.out.println("Informe o custo do transporte do produto "+(p+1)+":"+custo[p]);
            System.out.println("");
        }

        for (int prod = 0; prod < precos.length; prod++) {
            System.out.println("Informe o preço do produto:"+produtos[prod]);
            for (int lojas = 0; lojas < 4; lojas++) {
                System.out.printf("Preço do produto na loja "+(lojas+1)+":");
                precos[prod][lojas]=entrada.nextDouble();
            }
        }
        for (int prodImp = 0; prodImp < impostos.length; prodImp++) {
            for (int lojaImp = 0; lojaImp < 4; lojaImp++) {
                if (precos[prodImp][lojaImp]<=50){
                    impostos[prodImp][lojaImp]= precos[prodImp][lojaImp]*0.05;
                }else if (precos[prodImp][lojaImp]>=50.01 && precos[prodImp][lojaImp]<=100){
                    impostos[prodImp][lojaImp]= precos[prodImp][lojaImp]*0.10;
                }else{
                    impostos[prodImp][lojaImp]= precos[prodImp][lojaImp]*0.20;
                }

            }
        }

        for (int prod = 0; prod < 5; prod++) {
            for (int loja = 0; loja < 4; loja++) {
                System.out.println("----------------------------------------------");
                System.out.println("Nome do produto: "+produtos[prod]+ " - "+
                        "Custo do transporte:"+custo[prod]);
                precoFinal = precos[prod][loja] + impostos [prod][loja] + custo[prod];
                System.out.println("-------- Loja:"+(loja+1)+ "-------");
                System.out.println("--------Imposto= "+ fMoeda.format(impostos[prod][loja]));
                System.out.println("--------Preço= "+ fMoeda.format(precos[prod][loja]));
                System.out.println("--------Preço Final= "+ fMoeda.format(precoFinal));
            }
        }

    }
}
