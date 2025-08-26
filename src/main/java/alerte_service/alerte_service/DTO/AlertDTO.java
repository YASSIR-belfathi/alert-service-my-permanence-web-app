package alerte_service.alerte_service.DTO;

import java.time.LocalDate;
import java.util.Objects;

public class AlertDTO {
    private String engin;
    private String position;
    private String poste;
    private String demandeur;
    private String nom_panne;
    private LocalDate date_arret;
    private String heure_arret;
    private String systeme;
    private String type;
    private String duree_arret;
    private String description_pannes;
    private String permanencier;
    private String retour_avise;
    private LocalDate date_sortie;
    private String heure_sortie;
    private String retour_sortie;
    private boolean statut;

    public AlertDTO() {
    }

    public AlertDTO(String engin, String position, String poste, String demandeur, String nom_panne,
            LocalDate date_arret, String heure_arret, String systeme, String type, String duree_arret,
            String description_pannes, String permanencier, String retour_avise, LocalDate date_sortie,
            String heure_sortie, String retour_sortie, boolean statut) {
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

    public void setDate_sortie(LocalDate date_sortie) {
        this.date_sortie = date_sortie;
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

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof AlertDTO)) {
            return false;
        }

        AlertDTO alert = (AlertDTO) object;
        return Objects.equals(this.engin, alert.engin);
    }

    @Override
    public int hashCode() {
        return Objects.hash(engin);
    }

}
