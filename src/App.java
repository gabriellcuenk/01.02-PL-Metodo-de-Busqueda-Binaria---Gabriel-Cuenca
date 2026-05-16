import models.Persona;
import controllers.busquedaBinaria;
import java.util.*;

public class App {
    public static void main(String[] args) throws Exception {
        
        int cantPersonas;
        String nombre;
        int edad;
        int edadBuscada;
        List<Persona> Personas = new ArrayList<>();

        Scanner scan = new Scanner(System.in);

        System.out.println("Ingrese la cantidad de personas del listado: ");
        cantPersonas = scan.nextInt();

        scan.nextLine();

        for(int i=0; i<cantPersonas;i++){
            System.out.println("Ingrese Persona "+(i+1)+": ");
            System.out.println("Nombre: ");
            nombre = scan.nextLine();

            System.out.println("Edad: ");
            edad = scan.nextInt();
            scan.nextLine();
            while(edad<0){
                System.out.println("Valor ingresado incorrecto.");
                System.out.println("Ingrese la edad nuevamente (No puede ser negativo): ");
                edad = scan.nextInt();
                scan.nextLine();
            }
            
            Personas.add(new Persona(nombre, edad));
        }

        System.out.println("Edad de la persona a buscar: ");
        edadBuscada = scan.nextInt();
        scan.nextLine();
        while(edadBuscada<0){
            System.out.println("Valor ingresado incorrecto.");
            System.out.println("Ingrese la edad a buscar nuevamente (No puede ser negativo): ");
            edadBuscada = scan.nextInt();
            scan.nextLine();
        }

        scan.close();

        List<Persona> CopiaPersonas = new ArrayList<>(Personas);
        busquedaBinaria busqueda = new busquedaBinaria();

        busqueda.ordenarPorEdad(CopiaPersonas);
        Persona personaBuscada = busqueda.busquedaBinariaEdad(CopiaPersonas, edadBuscada);
        if (personaBuscada != null) {
            System.out.println("\nLa persona con la edad "+edadBuscada+" es: "+personaBuscada.getNombre());
        } else {
            System.out.println("\nNo se encontro a una persona con esa edad.");
        }
    }

}
