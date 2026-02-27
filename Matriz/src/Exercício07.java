import java.util.Scanner;

public class Exercício07 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);


        String[] cidade = new String[]{"Campinas", "Bauru", "Sorocaba", "Atibaia", "Santos"};
        double[][] distancia = new double[5][5];
        double consumoComb = 0, qtdComb = 0;

        System.out.println("------------------DISTÂNCIA ENTRE AS CIDADES-------------");
        for (int l = 0; l < 5; l++) {
            for (int c = 0; c < 5; c++) {
                if (l == c) {
                    distancia[l][c] = 0;
                } else {
                    System.out.println("Informe a distância entre a cidade de ( "
                            + cidade[l] + " ) e a cidade " + cidade[c] + ":");
                    distancia[l][c] = entrada.nextDouble();
                }
            }

        }
        System.out.println("Informe o consumo de combustível do veículo(Quantidade de km a cada 1 litro):");
        consumoComb = entrada.nextDouble();

        System.out.println("----------------PERCURSOS INFERIORES A 250 KM-----------");
        for (int l = 0; l < 5; l++) {
            for (int c = 0; c < 5; c++) {
                if (l == c) {
                    distancia[l][c] = 0;
                } else if (distancia[l][c] < 250) {
                    System.out.println("--Distância: " + distancia[l][c] + " km - entre a cidade"
                            + " ( " + cidade[l] + " ) " + "e" + " ) " + cidade[c]);
                }

            }
        }

        System.out.println("------------CONSUMO POR PERCURSO---------");
        for (int l = 0; l < 5; l++) {
            for (int c = 0; c < 5; c++) {
                if (l != c) {
                    qtdComb = distancia[l][c]/consumoComb;
                    System.out.println("Consumo entre a cidade ( " + cidade[l] + " ) e " + " ( "
                            + cidade[c] + " ):" + qtdComb);
                }
            }


        }
    }
}
