package ma.projet.beans;

import org.hibernate.Session;

import javax.persistence.*;
import java.util.List;

@Entity
@NamedQuery(
        name = "Femme.marieeDeuxFois",
        query = "SELECT m.femme FROM Mariage m " +
                "GROUP BY m.femme HAVING COUNT(m) >= 2"
)
@DiscriminatorValue("FEMME")
public class Femme extends Personne {

    //constructeur
    public  Femme(){
    }

    @OneToMany(mappedBy = "femme",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    private List<Mariage> mariages;




}
