import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AdopterDAO {
    private EntityManagerFactory factory;
    private EntityManager entityManager;

    public AdopterDAO(String databaseName) {
        Map<String, String> properties = new HashMap<>();
        properties.put("javax.persistence.jdbc.url", "jdbc:sqlite:" + databaseName);
        this.factory = Persistence.createEntityManagerFactory("ARCService", properties);
        this.entityManager = factory.createEntityManager();
    }

    public void store(Adopter adopter) throws Exception {
        entityManager.getTransaction().begin();
        entityManager.persist(adopter);
        entityManager.getTransaction().commit();
    }

    public void update(Adopter adopter) throws Exception {
        entityManager.getTransaction().begin();
        entityManager.merge(adopter);
        entityManager.getTransaction().commit();
    }

    public void remove(Adopter adopter) throws Exception {
        entityManager.getTransaction().begin();
        entityManager.remove(adopter);
        entityManager.getTransaction().commit();
    }

    // Searches for a corresponding primary key in the Adopter database
    public Adopter get(int id) throws Exception {
        Adopter adopter = entityManager.find(Adopter.class, id);
        return adopter;
    }

    @SuppressWarnings("unchecked")
    public List<Adopter> getAll() throws Exception {
        Query query = entityManager.createQuery("SELECT a FROM adopters a ORDER BY a.id");
        List<Adopter> adopters = (List<Adopter>) query.getResultList();
        return adopters;
    }

    public void close() {
        entityManager.close();
        factory.close();
    }

}