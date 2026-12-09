package ui;

import java.util.Scanner;

public class EntradaConsole {
    private final Scanner sc;

    public EntradaConsole(Scanner sc){
        this.sc = sc;
    }

    public String leLinha(String pergunta){
        System.out.println(pergunta);
        return sc.nextLine();
    }

    public int leOpcao(){
        System.out.println("Escolha uma opção: ");
        try{
            return Integer.parseInt(sc.nextLine().strip());
        } catch (NumberFormatException e){
            return -1;
        }
    }
}
