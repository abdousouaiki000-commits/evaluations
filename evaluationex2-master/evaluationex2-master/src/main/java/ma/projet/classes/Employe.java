package ma.projet.classes;

import javax.persistence.*;
import java.util.List;

@Entity
public class Employe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column
    private String nom;

    @Column
    private String prenom;

    @Column
    private String telephone;

    // 1 Employe peut gérer plusieurs projets
    @OneToMany(mappedBy = "employe")
    private List<Projet> projet;

    // relation avec table intermédiaire
    @OneToMany(mappedBy = "employe")
    private List<EmployeTache> employeTacheList;

    // GETTERS & SETTERS

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public List<Projet> getProjet() { return projet; }
    public void setProjet(List<Projet> projet) { this.projet = projet; }

    public List<EmployeTache> getEmployeTacheList() { return employeTacheList; }
    public void setEmployeTacheList(List<EmployeTache> employeTacheList) { this.employeTacheList = employeTacheList; }
}