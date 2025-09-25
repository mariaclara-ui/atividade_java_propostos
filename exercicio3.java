package org.example;
import java.util.Scanner;
public class exercicio3 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Adicione o primeiro número");
        int numero1= sc.nextInt();
        System.out.println("Adicioneo o segundo número");
        int numero2=sc.nextInt();
        System.out.println("Adicione o terceiro número");
        int numero3= sc.nextInt();
        System.out.println("Adicione o quarto número");
        int numero4= sc.nextInt();
        int resultado= (numero1*numero2)-(numero3*numero4);
        System.out.printf("O resultado será:" +resultado);
    }
}
