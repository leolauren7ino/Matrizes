import java.util.Scanner;

public class Exemplo03 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double[][] notas = new double[3][4];

        for (int a = 0; a< 3; a++) {
            System.out.println("Aluno "+(a+1));
            for (int n = 0; n < 3; n++) {
                System.out.println("Digite a "+(n+1)+" nota:");
                notas[a][n]= entrada.nextDouble();
                notas[a][3]+=notas[a][n];
                //soma as 3 notas do aluno
                notas[a][n]+=notas[a][n];
            }
            notas[a][3]=notas[a][3]/3;
        }
        //Listagem de Médias
        System.out.println();
        System.out.println("Listagem de Alunos - Média");
        for (int a = 0; a < 3; a++) {
            System.out.println("Aluno "+(a+1)+" - média:"+notas[a][3]);
        }
    }
}
