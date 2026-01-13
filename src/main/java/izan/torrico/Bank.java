/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package izan.torrico;

import java.util.Scanner;
import java.util.ArrayList;

/**
 *
 * @author torri
 */
public class Bank {

     static ArrayList ;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opc = 0;
        opc = sc.nextLine();

        do {
            opc = menu();
            switch (opc) {
                case 1:
                    ConsultarSaldo();
                case 2:
                    IngresarDinero();
                case 3:
                    SacarDinero();
                case 4:
                    RealizarTransferencia();
                case 5:
                    Exit();

            }

        }
                
    }

    public int menu(int opc) {
    }
    public static vid main

    findAccount(String name) {
        for (int i = 0; i < 2; i++) {
            System.out.println("Ingrese eñ nombre del titular");
            String holder = sc.nextLine();
            System.out.println("Ingrese el balance incial de la cuenta");
            double balance = sc.nextDouble();
            sc.nextLine();
            accounts.add(new Account(i + 1, balance, holder));

        }
    }

    public static void ConsultarSaldo() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nombre titular?");
        String titular;
        titular = sc.nextLine();

        

    }
}
