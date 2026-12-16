import java.util.Scanner;
import java.util.List;
import java.time.LocalDate;

public class Practical3 {

    public static void main(String[] args) {
        UserInterface ui = new UserInterface(new Scanner(System.in));

        if (args.length != 2) {
            ui.outputMessage("Usage: java Practical3 <database_file_name> <task>");
            return;
        }

        AnimalDAO animalDAO = null;
        AdopterDAO adopterDAO = null;
        AdoptionDAO adoptionDAO = null;
        try {
            animalDAO = new AnimalDAO(args[0]);
            adopterDAO = new AdopterDAO(args[0]);
            adoptionDAO = new AdoptionDAO(args[0]);
        }
        catch (Exception e) {
            System.out.println("Could not connect to database");
            System.out.println(e.getMessage());
            return;
        }

        switch (args[1]) {
            case ("1") -> { // add animal
                try {
                    Animal animal = ui.inputAnimal();
                    animalDAO.store(animal);
                    ui.outputMessage("Stored " + animal.toString());
                }
                catch (Exception e) {
                    System.out.println("Could not add animal.");
                }
                animalDAO.close();
                adopterDAO.close();
                adoptionDAO.close();
            }
            case ("2") -> { // add adopter
                try {
                    Adopter adopter = ui.inputAdopter();
                    adopterDAO.store(adopter);
                    ui.outputMessage("Stored " + adopter.toString());
                }
                catch (Exception e) {
                    System.out.println("Could not add adopter.");
                }
                animalDAO.close();
                adopterDAO.close();
                adoptionDAO.close();
            }
            case ("3") -> { // list all adopters (including their preferences)
                try {
                    List<Adopter> adopters = adopterDAO.getAll();
                    ui.getAdopterList(adopters);
                }
                catch (Exception e) {
                    System.out.println("Could not display adopters.");
                }
                animalDAO.close();
                adopterDAO.close();
                adoptionDAO.close();
            }
            case ("4") -> { // list all animals (including adoptions)
                try {
                    List<Animal> animals = animalDAO.getAll();
                    for (Animal animal: animals) {
                        System.out.printf(animal.toString());
                        List<Adoption> adoptions = adoptionDAO.getAllForAnimal(animal.getId());
                        try {
                            if (!adoptions.isEmpty()) {
                                for (Adoption adoption: adoptions) {
                                    Adopter adopter = adopterDAO.get(adoption.getAdopterId());
                                    if (adoption.getEnd() != null) {
                                        System.out.printf("    Adopted %s - %s by %s%n", adoption.getStart().toString(), adoption.getEnd().toString(), adopter.getName());
                                    }
                                    else {
                                        System.out.printf("    Adopted %s - present by %s%n", adoption.getStart().toString(), adopter.getName());
                                    }
                                }
                            }
                        }
                        catch (Exception e) {
                            System.out.println("Could not get adoption history.");
                        }
                    }
                }
                catch (Exception e) {
                    System.out.println("Could not display animals.");
                }
                animalDAO.close();
                adopterDAO.close();
                adoptionDAO.close();
            }
            case ("5") -> { // find matches (given an adopter, find matches)
                try {
                    Adopter adopter = ui.getAdopter(adopterDAO);
                    System.out.printf(adopter.toString());
                    ui.getPreferredSpecies(adopter);
                    List<Animal> matches = animalDAO.getAllPreferredSpecies(adopter.getPreferredSpecies());
                    for (int i = 0; i < matches.size(); i++) {
                        Animal animal = matches.get(i);
                        AdoptionId adoptionId = new AdoptionId(adopter.getId(), animal.getId());
                        if (adoptionDAO.isAdopted(animal.getId()) || adoptionDAO.get(adoptionId) != null) {
                            matches.remove(i);
                            i--;
                        }
                    }
                    ui.displayAnimals(matches);
                }
                catch (Exception e) {
                    System.out.println("Could not display matches.");
                }
                animalDAO.close();
                adopterDAO.close();
                adoptionDAO.close();
            }
            case ("6") -> { // adopt (enter adopter id and animal id)
                try {
                    Adopter adopter = ui.getAdopter(adopterDAO);
                    Animal animal = ui.getAnimal(adopter, animalDAO, adoptionDAO);
                    LocalDate start = ui.inputDate("adoption date");
                    Adoption adoption = new Adoption(adopter.getId(), animal.getId(), start, null);
                    adoptionDAO.store(adoption);
                    System.out.printf("%s adopted %s on %s%n", adopter.getName(), animal.getName(), adoption.getStart().toString());
                }
                catch (Exception e) {
                    System.out.println("Could not adopt animal.");
                    e.printStackTrace();
                }
                animalDAO.close();
                adopterDAO.close();
                adoptionDAO.close();
            }

            case ("7") -> { // unadopt (enter animal id)
                try {
                    Animal animal = ui.getAdoptedAnimal(animalDAO, adoptionDAO);
                    Adoption adoption = adoptionDAO.returnAnimal(animal.getId());
                    LocalDate end = ui.inputDate("return date");
                    adoption.setEnd(end);
                    adoptionDAO.update(adoption);
                    System.out.printf("%s returned to centre on %s", animal.getName(), adoption.getEnd().toString());
                }
                catch (Exception e) {
                    System.out.println("Could not return animal.");
                    e.printStackTrace();
                }
                animalDAO.close();
                adopterDAO.close();
                adoptionDAO.close();
            }

            default -> {
                ui.outputMessage("Invalid option.");
                animalDAO.close();
                adopterDAO.close();
                adoptionDAO.close();
                return;
            }
        }

    }
}
