package controllers;

import java.util.List;

import models.Persona;

public class busquedaBinaria {

    // Metodo de ordenamiento por edad (Bubble Sort) para que la busqueda binaria funcione correctamente
    public void ordenarPorEdad(List<Persona> personas) {
        for(int i=0; i<personas.size()-1; i++){
            for(int j=0; j<personas.size()-1; j++){
                if(personas.get(j).getEdad() > personas.get(j+1).getEdad()){
                    // Intercambiar
                    Persona temp = personas.get(j);
                    personas.set(j, personas.get(j+1));
                    personas.set(j+1, temp);
                }
            }
        }
    }

    // Metodo de busqueda binaria por edad
    public Persona busquedaBinariaEdad(List<Persona> personas, int edad) {
        int bajo = 0;
        int alto = personas.size() - 1;
        
        while (bajo <= alto) {

            int centro = (bajo + alto) / 2;
            Persona persona = personas.get(centro);
            System.out.println();
            for(int i=bajo; i<=alto; i++){
                System.out.print(" | "+personas.get(i).getEdad()+" | ");
            }

            if (persona.getEdad() == edad) {
                System.out.println("\n");
                System.out.println("bajo="+bajo+" alto="+alto+" centro="+centro+" valorCentro="+persona.getEdad()+" --> ENCONTRADO");
                return persona;
            } else if (persona.getEdad() < edad) {
                System.out.println("\n");
                System.out.println("bajo="+bajo+" alto="+alto+" centro="+centro+" valorCentro="+persona.getEdad()+" --> DERECHA");
                bajo = centro + 1;
            } else {
                System.out.println("\n");
                System.out.println("bajo="+bajo+" alto="+alto+" centro="+centro+" valorCentro="+persona.getEdad()+" --> IZQUIERDA");
                alto = centro - 1;
            }

        }

        return null; // No se encontro una persona con esa edad
    }


}
