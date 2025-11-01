package laboratoriostringmath;

import java.util.Scanner;
import java.util.InputMismatchException;

public class LaboratorioStringMath {
    
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int opcion = 0;
        
        do { // Uso de bucle do-while
            System.out.println("===== MENU PRINCIPAL =====");
            System.out.println("1. Metodos de String");
            System.out.println("2. Comparacion de cadenas");
            System.out.println("3. Metodos de Math");
            System.out.println("4. Uso combinado String + Math");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opcion: ");

            try {
                opcion = entrada.nextInt();
                
                switch (opcion) { // Uso de switch
                    case 1 -> OperacionString.metodosString(entrada);
                    case 2 -> OperacionString.compararCadenas(entrada);
                    case 3 -> OperacionMath.metodosMath(entrada);
                    case 4 -> OperacionMath.stringYMath(entrada);
                    case 5 -> System.out.println("Saliendo del programa...");
                    default -> System.out.println("Opcion no valida.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Ingrese un numero entero para la opcion del menu.");
                entrada.nextLine();
                opcion = 0;
            }

        } while (opcion != 5);

        entrada.close();
    }
}


class OperacionString {
    
    
    public static void metodosString(Scanner entrada) {
        System.out.println("\n----- Metodos de String -----");
        entrada.nextLine(); 
        
        System.out.print("Ingrese una cadena de texto: ");
        String texto = entrada.nextLine();
        
        System.out.println("Longitud: " + texto.length());
        System.out.println("Mayusculas: " + texto.toUpperCase());
        System.out.println("Minusculas: " + texto.toLowerCase());
        
        if (texto.length() > 0) {
            System.out.println("Primer caracter: " + texto.charAt(0));
            System.out.println("Ultimo caracter: " + texto.charAt(texto.length() - 1));
        } else {
            System.out.println("La cadena esta vacia.");
        }

        System.out.println();
    }

    
    public static void compararCadenas(Scanner entrada) {
        System.out.println("\n----- Comparacion de Cadenas -----"); 
        entrada.nextLine(); 
        
        System.out.print("Ingrese la primera cadena: ");
        String cadenaUno = entrada.nextLine();
        
        System.out.print("Ingrese la segunda cadena: ");
        String cadenaDos = entrada.nextLine();
        
        System.out.println("Son iguales con equals()? " + cadenaUno.equals(cadenaDos));
        System.out.println("Son iguales ignorando mayusculas/minusculas? " 
                            + cadenaUno.equalsIgnoreCase(cadenaDos));
        
        System.out.println();
    }
}


class OperacionMath {

    
    public static void metodosMath(Scanner entrada) {
        System.out.println("\n----- Metodos de Math -----");
        double numero = 0;
        boolean entradaValida = false;
        
        while (!entradaValida) {
            try {
                System.out.print("Ingrese un numero decimal: ");
                numero = entrada.nextDouble();
                entradaValida = true;
            } catch (InputMismatchException e) {
                System.out.println("Error: Ingrese un valor numerico decimal valido.");
                entrada.nextLine();
            }
        }
        
        System.out.println("Valor absoluto: " + Math.abs(numero));
        System.out.println("Redondeo (round): " + Math.round(numero));
        System.out.println("Redondeo hacia abajo (floor): " + Math.floor(numero));
        System.out.println("Potencia al cuadrado: " + Math.pow(numero, 2));
        System.out.println("Raiz cuadrada: " + Math.sqrt(numero));
        
        System.out.println();
    }

    
    public static void stringYMath(Scanner entrada) {
        System.out.println("\n----- Uso combinado String + Math -----");
        entrada.nextLine();
        
        System.out.print("Ingrese un numero en formato de texto (ejemplo 123.45): ");
        String cadenaNumero = entrada.nextLine();
        
        try {
            double valor = Double.parseDouble(cadenaNumero);
            
            System.out.println("Numero convertido: " + valor);
            System.out.println("Valor absoluto: " + Math.abs(valor));
            System.out.println("Redondeo: " + Math.round(valor));
            System.out.println("Raiz cuadrada: " + Math.sqrt(valor));
        } catch (NumberFormatException e) {
            System.out.println("Error: la cadena ingresada no es un numero valido.");
        }
        
        System.out.println();
    }
}