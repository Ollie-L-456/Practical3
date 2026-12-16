import java.util.Objects;
import javax.persistence.Embeddable;
import javax.persistence.Column;
import java.io.Serializable;

// Creates an Id for the adoptions database composed of the two foreign keys adopter_id and animal_id
@Embeddable
public class AdoptionId implements Serializable {
    @Column(name = "adopter_id")
    private int adopterId;

    @Column(name = "animal_id")
    private String animalId;

    public AdoptionId(int adopterId, String animalId) {
        this.adopterId = adopterId;
        this.animalId = animalId;
    }

    public AdoptionId() {
    }

    public int getAdopterId() {
        return adopterId;
    }

    public void setAdopterId(int adopterId) {
        this.adopterId = adopterId;
    }

    public String getAnimalId() {
        return animalId;
    }

    public void setAnimalId(String animalId) {
        this.animalId = animalId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(adopterId, animalId);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null) {
            return false;
        }

        if (obj instanceof AdoptionId) {
            if ((((AdoptionId) obj).getAdopterId() == adopterId) && (((AdoptionId) obj).getAnimalId().equals(animalId))) {
                return true;
            }
        }
        return false;
    }
}
