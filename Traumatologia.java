public class Traumatologia extends Pacient {
    private static final long serialVersionUID = 1L;

    private String zona;


public Traumatologia(String codi, String nom, int edat, boolean alergia, String zona) {
        super(codi, nom, edat, alergia); // lo mateix q a les altres classes
        this.zona = zona;
    }


public String getZona() {
        return zona;
    }








}