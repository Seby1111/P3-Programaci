package domini;

import java.io.Serializable;

/**
 * Classe abstracta que representa un pacient genèric de la sala d'espera d'urgències.
 * Emmagatzema les dades comunes a totes les especialitats (codi, nom, edat, al·lèrgia
 * i grau d'urgència).
 */
public abstract class Pacient implements Serializable {
    private static final long serialVersionUID = 1L;

    protected String codi;
    protected String nom;
    protected int edat;
    protected boolean alergia;
    protected double grauUrgencia;

    /**
     * Constructor de la classe Pacient. Inicialitza el grau d'urgència a 0.0.
     *
     * @param codi Codi identificador del pacient.
     * @param nom Nom del pacient.
     * @param edat Edat del pacient.
     * @param alergia Indica si el pacient té al·lèrgia a algun medicament.
     * @throws IllegalArgumentException Si l'edat és negativa.
     */
    public Pacient(String codi, String nom, int edat, boolean alergia) {
        if (edat < 0) {
            throw new IllegalArgumentException("L'edat no pot ser negativa.");
        }
        this.codi = codi;
        this.nom = nom;
        this.edat = edat;
        this.alergia = alergia;
        this.grauUrgencia = 0.0;
    }

    /**
     * Crea i retorna una còpia exacta del pacient, incloent-hi el seu grau d'urgència.
     *
     * @return Una nova instància de la subclasse de Pacient corresponent amb les mateixes dades.
     */
    public abstract Pacient copia();

    /**
     * Calcula i assigna el grau d'urgència base del pacient en funció de la seva edat
     * (edat / 20.0), limitat a un màxim de 5.0.
     */
    public void GrauUrgencia() {
        double grau = edat / 20.0;
        if (grau > 5.0) {
            grau = 5.0;
        }
        this.grauUrgencia = grau;
    }

    /**
     * Incrementa el grau d'urgència del pacient en els punts indicats,
     * sense superar el màxim de 5.0.
     *
     * @param x Punts d'urgència a sumar.
     */
    public void incrementarUrgencia(double x) {
        this.grauUrgencia += x;
        if (this.grauUrgencia > 5.0) {
            this.grauUrgencia = 5.0;
        }
    }

    /**
     * Retorna el codi identificador del pacient.
     *
     * @return Codi del pacient.
     */
    public String getCodi() {
        return codi;
    }

    /**
     * Retorna el nom del pacient.
     *
     * @return Nom del pacient.
     */
    public String getNom() {
        return nom;
    }

    /**
     * Retorna l'edat del pacient.
     *
     * @return Edat del pacient.
     */
    public int getEdat() {
        return edat;
    }

    /**
     * Indica si el pacient té al·lèrgia a algun medicament.
     *
     * @return true si té al·lèrgia, false en cas contrari.
     */
    public boolean getAlergia() {
        return alergia;
    }

    /**
     * Retorna el grau d'urgència actual del pacient.
     *
     * @return Grau d'urgència del pacient (entre 0.0 i 5.0).
     */
    public double getGrauUrgencia() {
        return grauUrgencia;
    }

    /**
     * Retorna una cadena de text amb les dades bàsiques del pacient.
     *
     * @return Informació del pacient en format String.
     */
    public String toString() {
        return "Codi: " + codi + " | Nom: " + nom + " | Edat: " + edat +
                " | Al·lèrgia: " + alergia +
                " | Grau Urgència: " + String.format("%.2f", grauUrgencia);
    }

}