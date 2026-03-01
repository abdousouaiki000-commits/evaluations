package ma.projet.beans;

import javax.persistence.*;
import java.util.Date;


@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "type_personne")
public class Personne {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column
    private String nom;
    @Column
    private String prenom;
    @Column
    private String telephone;
    @Column
    private String adress;
    @Column
    @Temporal(TemporalType.DATE)
    private Date dateNaissance;


    //constructeur par defaut
    public Personne(){

    }
    //constructeur



    public Personne(String nom,String prenom,String adress,String telephone,Date dateNaissance) {
        this.nom = nom;
        this.prenom = prenom;
        this.adress = adress;
        this.telephone = telephone;
        this.dateNaissance = dateNaissance;
    }


//getters ans setters



    public void setDateNaissance(Date dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    public Personne(Date dateNaissance) {
        this.dateNaissance = dateNaissance;
    }


    public String getAddress() {
        return adress;
    }

    public void setAdress(String adress) {
        this.adress = adress;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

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
}
