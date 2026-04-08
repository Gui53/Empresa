package pricipal;

import java.util.Scanner;
import model.Empresa;
import model.Restaurante;

public class Main {
    
    public static void main(String[]args){
        
        Empresa empresa = new Empresa();
        
        Restaurante restaurante = new Restaurante();
        
        empresa.ler();
        
        empresa.imprimir();
        
        restaurante.ler();
        
        restaurante.imprimir();
    }
}
