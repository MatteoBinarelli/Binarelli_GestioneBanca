package gestionebanca;

import java.util.Scanner;

public class GestioneBanca{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("----Gestione Conto----");
        System.out.println("----Fai una scelta----");
        do{
            System.out.println("1. Autenticati come correntista"); //richiede verifica identità
            System.out.println("0 Esci");
            System.out.println("Inserisci la tua scelta: ");
            scelta = sc.nextInt();

            switch (scelta){
                case 1:

            }

        }while(scelta != 0){

        }
    }
}

