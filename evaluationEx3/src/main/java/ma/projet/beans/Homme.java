package ma.projet.beans;

import javax.persistence.*;
import java.util.List;

@Entity
@DiscriminatorValue("HOMME")
public class Homme extends Personne{
    //constructeur
    public  Homme(){
    }

    public List<Mariage> getMariages() {
        return mariages;
    }

    public void setMariages(List<Mariage> mariages) {
        this.mariages = mariages;
    }

    @OneToMany(mappedBy = "homme",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    private List<Mariage> mariages;
}
