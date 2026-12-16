import java.util.Scanner;
import java.util.List;
import java.time.LocalDate;

public class UserInterface {
    private Scanner scanner;

    public UserInterface(Scanner scanner) {
        this.scanner = scanner;
    }

    public int inputPositiveInt(String prompt, String error) {
        int number = -1;
        String err = "";
        do { 
            outputMessage(err + prompt);
            if (scanner.hasNextInt()) {
                number = scanner.nextInt();
            }
            scanner.nextLine();
            err = error + "\n";
        }
        while (number < 0);
        return number;
    }

    public String inputString(String prompt, String error) {
        String value;
        String err = "";
        do { 
            outputMessage(err + prompt);
            value = scanner.nextLine().trim();
            err = error + "\n";
        }
        while (value.equals(""));
        return value.trim();
    }

    public LocalDate inputDate(String prompt) {
        LocalDate value = null;
        do { 
            outputMessage("Please enter " + prompt.toLowerCase() + ":");
            String input = scanner.nextLine().trim();
            try {
                value = LocalDate.parse(input);
            }
            catch (Exception e) {
                outputMessage("Invalid date. Use YYYY-MM-DD.");
            }
        }
        while (value == null);
        return value;
    }

    public int inputPositiveInt(String text) {
        return inputPositiveInt("Please enter " + text.toLowerCase() + ":", "Invalid " + text.toLowerCase() + ".");
    }

    public String inputString(String text) {
        return inputString("Please enter " + text.toLowerCase() + ":", text + " cannot be blank.");
    }

    public Adopter inputAdopter() {
        String name = inputString("Adopter name");
        String phone = inputString("Adopter phone number");
        String email = inputString("Adopter email address");
        String address = inputString("Adopter address"); 
        String species = inputString("Please enter species the adopter is interested in adopting:", "Must specify at least one species.");
        Adopter adopter = new Adopter(name, phone, email, address, species);
        return adopter;
    }

    public Animal inputAnimal() {
        String id = inputString("Animal id");
        String name = inputString("Animal name");
        String species = inputString("Animal species"); 
        String breed = inputString("Animal breed");
        String sex = inputString("Please enter animal sex [male/female]:", "Animal sex cannot be blank.");
        String personality = inputString("Animal personality");
        LocalDate arrival = inputDate("Animal arrival date");
        Animal animal = new Animal(id, name, species, breed, sex, personality, arrival);
        return animal;
    }

    public void displayAdopters(List<Adopter> adopters) {
        for (Adopter adopter: adopters) {
            System.out.printf(adopter.toString());
        }
    }

    public void displayAnimals(List<Animal> animals) {
        for (Animal animal: animals) {
            System.out.println(animal.toString());
        }
    }

    public void outputMessage(String msg) {
        System.out.println(msg);
    }

    public void getAdopterList(List<Adopter> adopters) {
        for (Adopter adopter: adopters) {
            System.out.printf(adopter.toString());
            getPreferredSpecies(adopter);
        }
    }

    public void getPreferredSpecies(Adopter adopter) {
        System.out.print("    Preferred species: ");
        System.out.println(String.join(", ", adopter.getPreferredSpecies()));
    }

    // Prompts the user for a valid adopter Id, looping the prompt until a valid adopter Id is input.
    public Adopter getAdopter(AdopterDAO adopterDAO) {
        boolean validId = false;
        int adopterId = 0;
        Adopter adopter = null;
        while (!validId) {
            System.out.println("Please enter adopter id:");
            if (scanner.hasNextInt()) {
                adopterId = scanner.nextInt();
                scanner.nextLine();
            }
            else {
                System.out.println("Invalid adopter id.");
            }
            try {
                adopter = adopterDAO.get(adopterId);
                if (adopter != null) {                                                                                                               
                    validId = true;
                }
                else {
                    System.out.println("Invalid adopter id.");
                }
            }
            catch (Exception e) {
                System.out.println("Invalid adopter id.");
            }
        }
        return adopter;
    }

    // Once adopter Id is prompted, prompts the user for a valid animal Id, looping the prompt until a valid animal Id is input.
    public Animal getAnimal(Adopter adopter, AnimalDAO animalDAO, AdoptionDAO adoptionDAO) {
        String animalId = null;
        boolean validId = false;
        Animal animal = null;
        while (!validId) {
            System.out.println("Please enter an animal id:");
            if (scanner.hasNextLine()) {
                animalId = scanner.nextLine().trim();
            }
            else {
                System.out.println("Invalid animal id.");
            }
            try {
                animal = animalDAO.get(animalId);
                AdoptionId adoptionId = new AdoptionId(adopter.getId(), animal.getId());

                // Checks that the animal for said animal Id exists in a given database, that the animal is not currently adopted and 
                // that the adopter has not previously adopted the given animal.
                if (animal != null && !adoptionDAO.isAdopted(animal.getId()) && adoptionDAO.get(adoptionId) == null) {
                    validId = true;
                }
                else {
                    System.out.println("Invalid animal id.");
                }
            }
            catch (Exception e) {
                System.out.println("Invalid animal id.");
            }
        }
        return animal;
    }

    // Prompts the user for a valid animal Id to return the animal to the centre.
    public Animal getAdoptedAnimal(AnimalDAO animalDAO, AdoptionDAO adoptionDAO) {
        String animalId = null;
        boolean validId = false;
        Animal animal = null;
        while (!validId) {
            System.out.println("Please enter an animal id:");
            if (scanner.hasNextLine()) {
                animalId = scanner.nextLine().trim();
            }
            else {
                System.out.println("Invalid animal id.");
            }
            try {
                animal = animalDAO.get(animalId);

                // Checks that the animal currently exists in the database and that the animal is currently adopted by someone. 
                if (animal != null && adoptionDAO.isAdopted(animal.getId())) {
                    validId = true;
                }
                else {
                    System.out.println("Invalid animal id.");
                }
            }
            catch (Exception e) {
                System.out.println("Invalid animal id.");
            }
        }
        return animal;
    }

}

