package ma.projet.classes;

import javax.persistence.*;
import java.util.Date;
import java.util.List;

@NamedQuery(
        name = "Tache.prixSuperieur",
        query = "from Tache t where t.prix > :prix"
)

@Entity
public class Tache {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column
    private String nom;

    @Column
    private Date dateDebut;

    @Column
    private Date dateFin;

    @Column
    private double prix;

    // plusieurs tâches appartiennent à 1 projet
    @ManyToOne
    @JoinColumn(name = "projet_id")
    private Projet projet;

    // relation avec table intermédiaire
    @OneToMany(mappedBy = "tache")
    private List<EmployeTache> employeTacheList;

    // ===== GETTERS & SETTERS =====

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public Date getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(Date dateDebut) {
        this.dateDebut = dateDebut;
    }

    public Date getDateFin() {
        return dateFin;
    }

    public void setDateFin(Date dateFin) {
        this.dateFin = dateFin;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public Projet getProjet() {
        return projet;
    }

    public void setProjet(Projet projet) {
        this.projet = projet;
    }

    public List<EmployeTache> getEmployeTacheList() {
        return employeTacheList;
    }

    public void setEmployeTacheList(List<EmployeTache> employeTacheList) {
        this.employeTacheList = employeTacheList;
    }
}