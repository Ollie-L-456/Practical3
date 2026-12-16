import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AdoptionDAO {
    private EntityManagerFactory factory;
    private EntityManager entityManager;

    public AdoptionDAO(String databaseName) {
        Map<String, String> properties = new HashMap<>();
        properties.put("javax.persistence.jdbc.url", "jdbc:sqlite:" + databaseName);
        this.factory = Persistence.createEntityManagerFactory("ARCService", properties);
        this.entityManager = factory.createEntityManager();
    }

    public void store(Adoption adoption) throws Exception {
        entityManager.getTransaction().begin();
        entityManager.persist(adoption);
        entityManager.getTransaction().commit();
    }

    public void update(Adoption adoption) throws Exception {
        entityManager.getTransaction().begin();
        entityManager.merge(adoption);
        entityManager.getTransaction().commit();
    }

    public void remove(Adoption adoption) throws Exception {
        entityManager.getTransaction().begin();
        entityManager.remove(adoption);
        entityManager.getTransaction().commit();
    }

    // Searches for a corresponding primary key in the adoption database
    public Adoption get(AdoptionId id) throws Exception {
        Adoption adoption = entityManager.find(Adoption.class, id);
        return adoption;
    }

    // Returns the adoption record for an animal that is currently adopted so that is can be set an end adoption date and returned to the adoption centre. 
    public Adoption returnAnimal(String animalId) {
        Query query = entityManager.createQuery("Select a FROM adoptions a WHERE a.animalId = ?1 AND a.end IS null");
        Adoption adoption = (Adoption) query.setParameter(1, animalId).getSingleResult();
        return adoption;
    }

    // Returns all adoption records
    @SuppressWarnings("unchecked")
    public List<Adoption> getAll() throws Exception {
        Query query = entityManager.createQuery("SELECT a FROM adoptions a ORDER BY a.animalId");
        List<Adoption> adoptions = (List<Adoption>) query.getResultList();
        return adoptions;
    }

    // Returns all adoption records for a single animal.
    @SuppressWarnings("unchecked")
    public List<Adoption> getAllForAnimal(String animalId) throws Exception {
        Query query = entityManager.createQuery("SELECT a FROM adoptions a WHERE a.animalId = ?1 ORDER BY a.animalId", Adoption.class);
        List<Adoption> adoptions = (List<Adoption>) query.setParameter(1, animalId).getResultList();
        return adoptions;
    }

    // Iterates through all adoption records for a given animalId to see if any of the instances have a null end value. If so the animal is currently adopted.
    public boolean isAdopted(String animalId) {
        try {
            List<Adoption> adoptions = getAllForAnimal(animalId);
            for (Adoption adoption: adoptions) {
                if (adoption.getEnd() == null) {
                    return true;
                }
            }
        }
        catch (Exception e) {
            System.out.println("Invalid animal id.");
        }
        return false;
    }

    public void close() {
        entityManager.close();
        factory.close();
    }

}