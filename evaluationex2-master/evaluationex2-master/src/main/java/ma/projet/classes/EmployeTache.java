package ma.projet.classes;

import javax.persistence.*;
import java.util.Date;

@Entity
public class EmployeTache {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column
    private Date dateDebutreelle;

    @Column
    private Date dateFinreelle;

    // relation vers Employe
    @ManyToOne
    @JoinColumn(name = "employe_id")
    private Employe employe;

    // relation vers Tache
    @ManyToOne
    @JoinColumn(name = "tache_id")
    private Tache tache;

    // GETTERS & SETTERS

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Date getDateDebutreelle() { return dateDebutreelle; }
    public void setDateDebutreelle(Date dateDebutreelle) { this.dateDebutreelle = dateDebutreelle; }

    public Date getDateFinreelle() { return dateFinreelle; }
    public void setDateFinreelle(Date dateFinreelle) { this.dateFinreelle = dateFinreelle; }

    public Employe getEmploye() { return employe; }
    public void setEmploye(Employe employe) { this.employe = employe; }

    public Tache getTache() { return tache; }
    public void setTache(Tache tache) { this.tache = tache; }
}