package Main;

import java.util.Scanner;
import model.Empresa;
import model.Restaurante;

public class main {
    
    public static void main(String[]args){
        
        Empresa empresa = new Empresa();
        
        Restaurante restaurante = new Restaurante();
        
        /*empresa.ler();
        
        empresa.imprimir();*/
        
        restaurante.ler();
        
        restaurante.imprimir();
    }
}
