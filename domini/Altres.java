package domini;

/**
 * Classe que representa un pacient de la categoria Altres.
 * Emmagatzema una breu explicació donada pel pacient.
 */
public class Altres extends Pacient {
    private static final long serialVersionUID = 1L;

    private String explicacio;

    /**
     * Constructor de la classe Altres.
     *
     * @param codi Codi identificador del pacient.
     * @param nom Nom del pacient.
     * @param edat Edat del pacient.
     * @param alergia Indica si el pacient té al·lèrgia a algun medicament.
     * @param explicacio Breu explicació dels símptomes del pacient.
     */
    public Altres(String codi, String nom, int edat, boolean alergia, String explicacio) {
        super(codi, nom, edat, alergia);
        this.explicacio = explicacio;
    }

    /**
     * Retorna la breu explicació proporcionada pel pacient.
     *
     * @return Explicació dels símptomes del pacient.
     */
    public String getExplicacio() {
        return explicacio;
    }

    /**
     * Modifica la breu explicació dels símptomes del pacient.
     *
     * @param explicacio Nova explicació dels símptomes.
     */
    public void setExplicacio(String explicacio) {
        this.explicacio = explicacio;
    }

    /**
     * Retorna una cadena de text amb totes les dades del pacient de la categoria Altres.
     *
     * @return Informació del pacient en format String.
     */
    public String toString() {
        return super.toString() + " | Especialitat: Altres | Explicació: " + explicacio;
    }

    /**
     * Crea i retorna una còpia exacta d'aquest pacient de la categoria Altres,
     * incloent-hi el seu grau d'urgència actual.
     *
     * @return Una nova instància d'Altres amb les mateixes dades.
     */
        public Pacient copia(){
        Altres c = new Altres(this.codi, this.nom, this.edat, this.alergia, this.explicacio);
        c.grauUrgencia = this.grauUrgencia;
        return c;
    }
}