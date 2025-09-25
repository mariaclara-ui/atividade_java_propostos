package org.example;
import java.util.Scanner;
public class exercicio5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Qual e o codigo do primeiro lote?");
        int codigo1= sc.nextInt();
        System.out.println("Qual e o numero de peças do primeiro lote?");
        int numero1= sc.nextInt();
        System.out.println("Qual e o valor de cada peça do primeirolote?");
        int valor1= sc.nextInt();
        System.out.println("Qual e o codigo do segundo lote?");
        int codigo2= sc.nextInt();
        System.out.println("Qual e o numero de peças do segundo lote?");
        int numero2= sc.nextInt();
        System.out.println("Qual e o valor de cada peça do segundo lote?");
        int valor2= sc.nextInt();
        int resultado1=numero1*valor1;
        int resultado2=numero2*valor2;
        System.out.println("O valor d primeiro lote e :" +resultado1);
        System.out.println("O alor do segundo lote e :"+resultado2);
    }
}
