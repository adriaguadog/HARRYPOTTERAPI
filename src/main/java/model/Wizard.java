package model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serializable;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString

public class Wizard implements Serializable {
    private UUID id;
    private String name;
    private String[] alternateNames;
    private String species;
    private String gender;
    private String house;
    private String dateOfBirth;
    private long yearOfBirth;
    private boolean wizard;
    private String ancestry;
    private String eyeColour;
    private String hairColour;
    private Wand wand;
    private String patronus;
    private boolean hogwartsStudent;
    private boolean hogwartsStaff;
    private String actor;
    private Object[] alternateActors;
    private boolean alive;
    private String image;

    public void mostrarDatos(){
        System.out.println("name = " + name);
        System.out.println("species = " + species);
        System.out.println("gender = " + gender);
        System.out.println("house = " + house);
        System.out.println("ancestry = " + ancestry);
        System.out.println("wand = " + wand);
        System.out.println("patronus = " + patronus);}
}

// Wand.java

@lombok.Data
 class Wand {
    private String wood;
    private String core;
    private double length;
}
