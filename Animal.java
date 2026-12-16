import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Column;
import javax.persistence.ManyToMany;                                                       

@Entity(name = "animals")
public class Animal {

    @Column
    private String name;

    @Id
    @Column(name = "id")
    private String id;

    @Column
    private String sex; 

    @Column
    private String species;

    @Column
    private String breed;

    @Column
    private String personality;

    @Column
    private LocalDate arrival;

    public Animal(String id, String name, String species, String breed, String sex, String personality, LocalDate arrival) {
        this.id = id;
        this.name = name;
        this.sex = sex;
        this.species = species;
        this.breed = breed;
        this.personality = personality;
        this.arrival = arrival;
    }

    public Animal() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    public String getPersonality() {
        return personality;
    }

    public void setPersonality(String personality) {
        this.personality = personality;
    }

    public LocalDate getArrival() {
        return arrival;
    }

    public void setArrival(LocalDate arrival) {
        this.arrival = arrival;
    }

    @Override
    public String toString() {
        return String.format("%s %s %s %s (%s) arrived %s %s%n", name, id, sex, species, breed, arrival.toString(), personality);
    }

}