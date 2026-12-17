package domini;

/**
 * Classe que representa un pacient de l'especialitat de Traumatologia.
 * Emmagatzema la zona del cos on el pacient té la lesió.
 */
public class Traumatologia extends Pacient {
    private static final long serialVersionUID = 1L;

    private String zona;

    /**
     * Constructor de la classe Traumatologia.
     *
     * @param codi Codi identificador del pacient.
     * @param nom Nom del pacient.
     * @param edat Edat del pacient.
     * @param alergia Indica si el pacient té al·lèrgia a algun medicament.
     * @param zona Zona del cos on el pacient té la lesió.
     */
    public Traumatologia(String codi, String nom, int edat, boolean alergia, String zona) {
        super(codi, nom, edat, alergia); // lo mateix q a les altres classes
        this.zona = zona;
    }

    /**
     * Retorna la zona del cos on el pacient té la lesió.
     *
     * @return Zona de la lesió.
     */
    public String getZona() {
        return zona;
    }

    /**
     * Crea i retorna una còpia exacta d'aquest pacient de traumatologia,
     * incloent-hi el seu grau d'urgència actual.
     *
     * @return Una nova instància de Traumatologia amb les mateixes dades.
     */
    public Pacient copia(){
        Traumatologia c = new Traumatologia(this.codi, this.nom, this.edat, this.alergia, this.zona);
        c.grauUrgencia = this.grauUrgencia;
        return c;
    }
    /**
     * Retorna una cadena de text amb totes les dades del pacient de traumatologia.
     *
     * @return Informació del pacient en format String.
     */
    @Override
    public String toString() {
        return super.toString() + " | Especialitat: Traumatologia | Zona lesió: " + zona;
    }    

}