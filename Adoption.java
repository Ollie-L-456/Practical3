import java.time.LocalDate;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.EmbeddedId;
import javax.persistence.IdClass;
import javax.persistence.Column;

@Entity(name = "adoptions")
@IdClass(AdoptionId.class)
public class Adoption {

    @Id
    @Column(name = "adopter_id")
    private int adopterId;

    @Id
    @Column(name = "animal_id")
    private String animalId;

    @Column
    private LocalDate start;

    @Column 
    private LocalDate end;

    public Adoption(int adopterId, String animalId, LocalDate start, LocalDate end) {
        this.adopterId = adopterId;
        this.animalId = animalId;
        this.start = start;
        this.end = end;
    }

    public Adoption() {
    }

    public int getAdopterId() {
        return adopterId;
    }

    public void setAdopter(int adopterId) {
        this.adopterId = adopterId;
    }

    public String getAnimalId() {
        return animalId;
    }

    public void setAnimalId(String animalId) {
        this.animalId = animalId;
    }

    public LocalDate getStart() {
        return start;
    }

    public void setStart(LocalDate start) {
        this.start = start;
    }

    public LocalDate getEnd() {
        return end;
    }

    public void setEnd(LocalDate end) {
        this.end = end;
    }
}
