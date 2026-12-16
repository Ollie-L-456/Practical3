import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;

public class AnimalDAO {
    private EntityManagerFactory factory;
    private EntityManager entityManager;

    public AnimalDAO(String databaseName) {
        Map<String, String> properties = new HashMap<>();
        properties.put("javax.persistence.jdbc.url", "jdbc:sqlite:" + databaseName);
        this.factory = Persistence.createEntityManagerFactory("ARCService", properties);
        this.entityManager = factory.createEntityManager();
    }

    public void store(Animal animal) throws Exception {
        entityManager.getTransaction().begin();
        entityManager.persist(animal);
        entityManager.getTransaction().commit();
    }

    public void update(Animal animal) throws Exception {
        entityManager.getTransaction().begin();
        entityManager.merge(animal);
        entityManager.getTransaction().commit();
    }

    public void remove(Animal animal) throws Exception {
        entityManager.getTransaction().begin();
        entityManager.remove(animal);
        entityManager.getTransaction().commit();
    }

    // Searches for a corresponding primary key in the Animal database
    public Animal get(String id) throws Exception {
        Animal animal = entityManager.find(Animal.class, id);
        return animal;
    }

    @SuppressWarnings("unchecked")
    public List<Animal> getAll() throws Exception {
        Query query = entityManager.createQuery("SELECT a FROM animals a ORDER BY a.id ASC");
        List<Animal> animals = (List<Animal>) query.getResultList();
        return animals;
    }

    // Returns all instances of a certain species in the database 
    @SuppressWarnings("unchecked")
    public List<Animal> getAllOfSpecie(String specie) throws Exception {
        Query query = entityManager.createQuery("SELECT a FROM animals a WHERE a.species = ?1 ORDER BY a.id", Animal.class);
        List<Animal> animals = (List<Animal>) query.setParameter(1, specie).getResultList();
        return animals;
    }

    // Iterates through a list of species calling getAllOfSpecies method to return a list of all potential matches for a adopter
    // There is no need to sort the list again as the preferred species list is already in alphabetical order
    @SuppressWarnings("unchecked")
    public List<Animal> getAllPreferredSpecies(List<String> preferredSpecies) throws Exception {
        List<Animal> matches = new ArrayList<>();
        for (String animal: preferredSpecies) {
            List<Animal> specie = getAllOfSpecie(animal);
            for (Animal match: specie) {
                matches.add(match);
            }
        }
        return matches;
    }

    public void close() {
        entityManager.close();
        factory.close();
    }

}