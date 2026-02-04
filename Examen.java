import java.util.Scanner;

public class Examen {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        

        
        int totalPersonas = 0;
        int hombres = 0;
        int mujeres = 0;

        char respuesta = 'n';
        char genero;
        int edad;

        while (respuesta != 's') {

            System.out.print("Ingresa el sexo (H/M): ");
            genero = sc.next().toLowerCase().charAt(0);

            if (genero != 'h' && genero != 'm') {
                System.out.println("Sexo incorrecto, intenta de nuevo.");
            } 
            else {

                System.out.print("Ingresa la edad: ");
                edad = sc.nextInt();

                if (edad < EDAD_MINIMA) {
                    System.out.println("Edad no válida.");
                } 
                else {

                    
                    totalPersonas++;

                    
                    switch (genero) {
                        case 'h':
                            hombres++;
                            break;
                        case 'm':
                            mujeres++;
                            break;
                    }

                     
                    System.out.print("Clasificación: ");

                    if (edad >= 1 && edad <= 15) {
                        System.out.println( "menor");
                    } 
                    else if (edad >= 16 && edad <= 21) {
                        System.out.println("joven");
                    } 
                    else if (edad >= 22 && edad <= 30) {
                        System.out.println("Adulto joven");
                    } 
                    else if (edad >= 31 && edad <= 60) {
                        System.out.println("Adulto");
                    } 
                    else {
                        System.out.println("Adulto mayor");
                    }
                }
            }

             
            System.out.print("¿Desea continuar? (s/n): ");
            respuesta = sc.next().toLowerCase().charAt(0);
        }

        
        System.out.println("\n----- RESUMEN -----");
        System.out.println("Total personas: " + totalPersonas);
        System.out.println("Hombres: " + hombres);
        System.out.println("Mujeres: " + mujeres);

        sc.close();
    }