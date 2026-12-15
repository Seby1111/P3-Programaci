/**
 * Classe que representa un pacient de l'especialitat de Ginecologia (dones de part).
 * Emmagatzema si és el primer fill i si la pacient té diabetis gestacional.
 */
public class Ginecologia extends Pacient{
    private static final long serialVersionUID = 1L;
    
    private boolean primerfill;
    private boolean diabetisgest;

    /**
     * Constructor de la classe Ginecologia.
     *
     * @param codi Codi identificador del pacient.
     * @param nom Nom del pacient.
     * @param edat Edat del pacient.
     * @param alergia Indica si el pacient té al·lèrgia a algun medicament.
     * @param primerfill Indica si és el primer fill de la pacient.
     * @param diabetisgest Indica si la pacient té diabetis gestacional.
     */
    public Ginecologia(String codi, String nom, int edat, boolean alergia, boolean primerfill, boolean diabetisgest) {
        super(codi, nom, edat, alergia); // crida a lo del pare i iniciialitza, i de pas el grau durgencia tb
        this.primerfill = primerfill;
        this.diabetisgest = diabetisgest;
    }

    /**
     * Calcula i assigna el grau d'urgència d'una pacient de ginecologia.
     * Parteix del grau base (edat / 20.0) i suma 0.3 si és el primer fill
     * i 0.5 si té diabetis gestacional, sense superar el màxim de 5.0.
     */
    @Override
    public void GrauUrgencia() {
        double grau = edat / 20.0;
        if (primerfill) {
            grau += 0.3;
        }
        if (diabetisgest) {
            grau += 0.5;
        }
        if (grau > 5.0) {
            grau = 5.0;
        }
        this.grauUrgencia = grau;
    }

    /**
     * Indica si és el primer fill de la pacient.
     *
     * @return true si és el primer fill, false en cas contrari.
     */
    public boolean isPrimerFill() {
        return primerfill;
    }

    /**
     * Indica si la pacient té diabetis gestacional.
     *
     * @return true si té diabetis gestacional, false en cas contrari.
     */
    public boolean isDiabetisGestacional() {
        return diabetisgest;
    }

    /**
     * Crea i retorna una còpia exacta d'aquest pacient de ginecologia,
     * incloent-hi el seu grau d'urgència actual.
     *
     * @return Una nova instància de Ginecologia amb les mateixes dades.
     */
        public Pacient copia(){
        Ginecologia c = new Ginecologia(this.codi, this.nom, this.edat, this.alergia, this.primerfill, this.diabetisgest);
        c.grauUrgencia = this.grauUrgencia;
        return c;
    }
    /**
     * Retorna una cadena de text amb totes les dades del pacient de ginecologia.
     *
     * @return Informació del pacient en format String.
     */
    @Override
    public String toString() {
        return super.toString() + " | Especialitat: Ginecologia | Primer fill: " + primerfill + " | Diabetis gestacional: " + diabetisgest;
    }
}