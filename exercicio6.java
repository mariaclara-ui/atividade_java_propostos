package org.example;
import java.util.Scanner;
public class exercicio6 {
    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        System.out.println("Adicione o valor da base:");
        double valorbase=  sc.nextInt();
        System.out.println("Adicione a altura:");
        double altura= sc.nextInt();
        System.out.println("Adicione o valor do raio:");
        double raio = sc.nextInt();
        System.out.println("Adicione a base maior do trapezio:");
        double basetrapezio = sc.nextInt();
        System.out.println("Adicione a base menor do trapezio:");
        double basemenor = sc.nextInt();
        System.out.println("Adicione a altura do trapezio:");
        double alturatrapezio = sc.nextInt();
        System.out.println("Adicione o lado do quadrado:");
        double ladomaior = sc.nextInt();
        System.out.println("Adicione o lado do retangulo:");
        double ladoretangulo = sc.nextInt();
        System.out.println("Adicione o lado menor do retangulo:");
        double ladomenor = sc.nextInt();
        double areatriangulo= valorbase*altura/2;
        System.out.println("A area do triangulo e:" +areatriangulo);
        double areacirculo= Math.pow(raio, 2) *3.14;
        System.out.println("A area do ciculo e:"+areacirculo);
        double areatrapezio=(basetrapezio+basemenor)*alturatrapezio/2
        System.out.println("A area do trapezio e:"+areatrapezio);
        double areaquadrado=Math.pow(ladomaior,2)
        System.out.println("A area do quadrado e:"+areaquadrado);
        double arearetangulo=ladoretangulo*ladomenor
        System.out.println("A area do retangulo e:"+arearetangulo);

    }
}

