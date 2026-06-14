package main;

import arvbin.AVL;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        if (args.length != 1) {
            System.err.println("Forneça o nome do arquivo TXT de entrada");
            return;
        }

        String fileName = args[0];

        try (Scanner scanner = new Scanner(new File(fileName))) {
            int qtdConjuntos = scanner.nextInt();
            AVL conjuntos = new AVL<>();

            for(int i = 0; i<qtdConjuntos; i++){
                int maiorX=0, maiorY=0, menorX=0, menorY=0;
                conjuntos = new AVL<Ponto,Ponto>((p1, p2) -> p1.compareTo(p2), ponto -> ponto);
                int pontos = scanner.nextInt();
                for (int j = 0; j<pontos;j++){
                    Ponto pteste = new Ponto(scanner.nextInt(),scanner.nextInt());
                    conjuntos.inserir(pteste);
                    if (j == 0){
                        menorX = pteste.getX();
                        maiorX = pteste.getX();
                        menorY = pteste.getY();
                        maiorY = pteste.getY();
                    }
                    else{
                        if (pteste.getX() <= menorX) menorX = pteste.getX();
                        if (pteste.getX() >= maiorX) maiorX = pteste.getX();
                        if (pteste.getY() <= menorY) menorY = pteste.getY();
                        if (pteste.getY() >= maiorY) maiorY = pteste.getY();
                    }

                }
                Ponto pTop = new Ponto(menorX,maiorY);
                Ponto pBottom = new Ponto(maiorX,menorY);
                conjuntos.emOrdem(System.out::print);
                System.out.println("");
                System.out.print(pTop.toString() + " " + pBottom.toString());
                System.out.println("");
            }




        } catch (IOException e) {
            System.err.println("Erro ao ler o arquivo: " + e.getMessage());
        }

    }
}
