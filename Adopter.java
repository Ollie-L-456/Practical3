import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Column;                                                     
import javax.persistence.JoinColumn;
import javax.persistence.UniqueConstraint;                                                       
import javax.persistence.OrderBy;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.ElementCollection;
import javax.persistence.CollectionTable;

@Entity(name = "adopters")
public class Adopter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column
    private String name;

    @Column
    private String phone;

    @Column 
    private String email;

    @Column 
    private String address;

    @ElementCollection 
    @CollectionTable(
        name = "preferred_species",                                                                   
        joinColumns = @JoinColumn(name = "adopter_id"),                                     
        uniqueConstraints = @UniqueConstraint(columnNames = {"adopter_id", "species"}) // Functions as a primary key                        
    )                                                                                          
    @Column(name = "species")
    @OrderBy("species")
    private List<String> preferredSpecies;

    public Adopter(String name, String phone, String email, String address, String species) {
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.address = address;
        preferredSpecies = new ArrayList<>(Arrays.asList(species.split(",")));
        trimpreferredSpecies();
        preferredSpecies.sort(null);
    }

    public Adopter() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<String> getPreferredSpecies() {
        return preferredSpecies;
    }

    public void setPreferredSpecies(List<String> preferredSpecies) {
        this.preferredSpecies = preferredSpecies;
        trimpreferredSpecies();
        preferredSpecies.sort(null);
    }

    @Override
    public String toString() {
        return String.format("%d %s %s %s %s%n", id, name, phone, email, address);
    }
    public void trimpreferredSpecies() {
        for(int i = 0; i < preferredSpecies.size(); i++) {
            preferredSpecies.set(i, preferredSpecies.get(i).trim());
        }
    }

}
