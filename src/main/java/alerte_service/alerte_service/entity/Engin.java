package alerte_service.alerte_service.entity;

public class Engin {

    private String name_engin;
    private Integer disponibility;

    public Engin(String name_engin, Integer disponibility) {
        this.name_engin = name_engin;
        this.disponibility = disponibility;
    }

    public String getName_engin() {
        return name_engin;
    }

    public void setName_engin(String name_engin) {
        this.name_engin = name_engin;
    }

    public Integer getDisponibility() {
        return disponibility;
    }

    public void setDisponibility(Integer disponibility) {
        this.disponibility = disponibility;
    }

}
