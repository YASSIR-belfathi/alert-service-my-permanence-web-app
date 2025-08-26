package alerte_service.alerte_service.entity;

import java.time.LocalDate;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document
public class Alert {

    @Id
    private String id_alert;

    @Field(name = "nom_engin")
    private String engin;

    @Field(name = "position")
    private String position;

    @Field(name = "poste")
    private String poste;

    @Field(name = "demandeur")
    private String demandeur;

    @Field(name = "nom_panne")
    private String nom_panne;

    @Field(name = "date_arrêt")
    private LocalDate date_arret;

    @Field(name = "heure_arrêt")
    private String heure_arret;

    @Field(name = "système")
    private String systeme;

    @Field(name = "type_problème")
    private String type;

    @Field(name = "durée_arrêt")
    private String duree_arret;

    @Field(name = "description_panne")
    private String description_pannes;

    @Field(name = "Permanencier")
    private String permanencier;

    @Field(name = "retour_avise")
    private String retour_avise;

    @Field(name = "date_sortie")
    private LocalDate date_sortie;

    @Field(name = "heure_sortie")
    private String heure_sortie;

    @Field(name = "retour_sortie")
    private String retour_sortie;

    @Field(name = "statut")
    private boolean statut;

    public Alert() {

    }

    public Alert(String engin, String position, String poste, String demandeur, String nom_panne, LocalDate date_arret,
            String heure_arret, String systeme, String type, String duree_arret, String description_pannes,
            String permanencier, String retour_avise, LocalDate date_sortie, String heure_sortie, String retour_sortie,
            boolean statut) {
        this.engin = engin;
        this.position = position;
        this.poste = poste;
        this.demandeur = demandeur;
        this.nom_panne = nom_panne;
        this.date_arret = date_arret;
        this.heure_arret = heure_arret;
        this.systeme = systeme;
        this.type = type;
        this.duree_arret = duree_arret;
        this.description_pannes = description_pannes;
        this.permanencier = permanencier;
        this.retour_avise = retour_avise;
        this.date_sortie = date_sortie;
        this.heure_sortie = heure_sortie;
        this.retour_sortie = retour_sortie;
        this.statut = statut;
    }

    public String getId_alert() {
        return id_alert;
    }

    public void setId_alert(String id_alert) {
        this.id_alert = id_alert;
    }

    public String getEngin() {
        return engin;
    }

    public void setEngin(String engin) {
        this.engin = engin;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String getPoste() {
        return poste;
    }

    public void setPoste(String poste) {
        this.poste = poste;
    }

    public String getDemandeur() {
        return demandeur;
    }

    public void setDemandeur(String demandeur) {
        this.demandeur = demandeur;
    }

    public String getNom_panne() {
        return nom_panne;
    }

    public void setNom_panne(String nom_panne) {
        this.nom_panne = nom_panne;
    }

    public LocalDate getDate_arret() {
        return date_arret;
    }

    public void setDate_arret(LocalDate date_arret) {
        this.date_arret = date_arret;
    }

    public String getHeure_arret() {
        return heure_arret;
    }

    public void setHeure_arret(String heure_arret) {
        this.heure_arret = heure_arret;
    }

    public String getSysteme() {
        return systeme;
    }

    public void setSysteme(String systeme) {
        this.systeme = systeme;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDuree_arret() {
        return duree_arret;
    }

    public void setDuree_arret(String duree_arret) {
        this.duree_arret = duree_arret;
    }

    public String getDescription_pannes() {
        return description_pannes;
    }

    public void setDescription_pannes(String description_pannes) {
        this.description_pannes = description_pannes;
    }

    public String getPermanencier() {
        return permanencier;
    }

    public void setPermanencier(String permanencier) {
        this.permanencier = permanencier;
    }

    public String getRetour_avise() {
        return retour_avise;
    }

    public void setRetour_avise(String retour_avise) {
        this.retour_avise = retour_avise;
    }

    public LocalDate getDate_sortie() {
        return date_sortie;
    }

    public void setDate_sortie(LocalDate data_sortie) {
        this.date_sortie = data_sortie;
    }

    public String getHeure_sortie() {
        return heure_sortie;
    }

    public void setHeure_sortie(String heure_sortie) {
        this.heure_sortie = heure_sortie;
    }

    public String getRetour_sortie() {
        return retour_sortie;
    }

    public void setRetour_sortie(String retour_sortie) {
        this.retour_sortie = retour_sortie;
    }

    public boolean isStatut() {
        return statut;
    }

    public void setStatut(boolean statut) {
        this.statut = statut;
    }

}