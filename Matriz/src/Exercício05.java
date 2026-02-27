import java.util.Random;
import java.util.Scanner;

public class Exercício05 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int[][] primeiroSem = new int[5][3];
        int[][] segundoSem = new int[5][3];
        int[][] anual = new int[5][3];
        int[] vetU = new int[3];
        int[] vetC = new int[5];

        int somaCurso = 0, somaUnidade = 0;
        int maiorMatricula = 0;



        //primeiro semestre
        for (int c = 0; c < 5; c++) {
            for (int u = 0; u < 3; u++) {
                System.out.println("Digite o número de alunos 1° Semestre do curso "+
                        (c+1)+" unidade "+(u+1)+":");
                primeiroSem[c][u]=entrada.nextInt();
            }
        }//fecha 1°For

        for (int c = 0; c < 5; c++) {
            for (int u = 0; u < 3; u++) {
                System.out.println("Digite o número de alunos 2° Semestre do curso "+
                        (c+1)+" unidade "+(u+1)+":");
                segundoSem[c][u]=entrada.nextInt();
            }
        }//fecha 2°For

        for (int c = 0; c < 5; c++) {
            for (int u = 0; u < 3; u++) {
                anual[c][u]+=primeiroSem[c][u]+segundoSem[c][u];
            }
        }//fecha for quantidade de matrículas por ano

        for (int u = 0; u < 3; u++) {
            for (int c = 0; c < 5; c++) {
                vetU[u]+=anual[c][u];
                if (anual[c][u]>maiorMatricula){
                    maiorMatricula=anual[c][u];
                }
            }


        }//FOR SOMA CURSO

        for (int c = 0; c < 5; c++) {
            for (int u = 0; u < 3; u++) {
                vetC[c]+=anual[c][u];
            }
        }
        System.out.println("-----------------------------------------------");
        System.out.println("QUANTIDADE DE ALUNOS POR CURSO E UNIDADE DO ANO");
        System.out.println("-----------------------------------------------");
        for (int c = 0; c < 5 ; c++) {
            System.out.println("Curso:"+(c+1));
            for (int u = 0; u < 3 ; u++) {
                System.out.println("Quantidade de matrículas unidade "+(u+1)+":"+anual[c][u]);
            }
        }
        System.out.println("-----------------------------------------------");
        System.out.println("QUANTIDADE DE MATRÍCULAS POR UNIDADE");
        System.out.println("-----------------------------------------------");


        for (int u = 0; u < 3; u++) {
            System.out.println("Quantidade de matrículas da unidade "+(u+1)+":"+vetU[u]);
        }

        System.out.println("-----------------------------------------------");
        System.out.println("QUANTIDADE DE MATRÍCULAS POR CURSO");
        System.out.println("-----------------------------------------------");

        for (int c = 0; c < 5; c++) {
            System.out.println("Quantidade de matrículas da unidade "+(c+1)+":"+vetC[c]);
        }

        System.out.println("-----------------------------------------------");
        System.out.println("MAIOR NÚMERO DE MATRÍCULAS");
        System.out.println("-----------------------------------------------");
        System.out.println("Maior número de matrículas:"+maiorMatricula);




    }
}
