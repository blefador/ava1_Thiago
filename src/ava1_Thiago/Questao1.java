package ava1_Thiago;
import java.util.Scanner;
public class Questao1{


    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double[] notas = new double[8];
        

        System.out.println("SISTEMA ESCOLAR");
        System.out.println("Digite as 8 notas do ano (0 a 10):");

        
        for (int i = 0; i < 8; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = entrada.nextDouble();
        }

      
        double[] mediasBimestrais = new double[4];
        for (int i = 0; i < 4; i++) {
            mediasBimestrais[i] = (notas[i * 2] + notas[i * 2 + 1]) / 2;
        }

        
        double mediaSemestre1 = (mediasBimestrais[0] + mediasBimestrais[1]) / 2;
        double mediaSemestre2 = (mediasBimestrais[2] + mediasBimestrais[3]) / 2;

        
        double mediaFinal = (mediaSemestre1 + mediaSemestre2) / 2;

      
        System.out.println("\n=== RESULTADOS ===");
        for (int i = 0; i < 4; i++) {
            System.out.printf("Média do %dº Bimestre: %.2f%n", (i + 1), mediasBimestrais[i]);
        }

        System.out.printf("%nMédia do 1º Semestre: %.2f%n", mediaSemestre1);
        System.out.printf("Média do 2º Semestre: %.2f%n", mediaSemestre2);
        System.out.printf("%nMÉDIA FINAL DO ANO: %.2f%n", mediaFinal);

        
        if (mediaFinal >= 7) {
            System.out.println("Situação: APROVADO");
        } else if (mediaFinal >= 5) {
            System.out.println("Situação: RECUPERAÇÃO");
        } else {
            System.out.println("Situação: REPROVADO");
        }

        entrada.close();
    }
}