package domini;

/**
 * Classe que representa un pacient de l'especialitat de Cardiologia.
 * Emmagatzema els minuts transcorreguts des de l'inici dels símptomes.
 */
public class Cardiologia extends Pacient {
    private static final long serialVersionUID = 1L;

    private int minutsSimptomes;

    /**
     * Constructor de la classe Cardiologia.
     *
     * @param codi Codi identificador del pacient.
     * @param nom Nom del pacient.
     * @param edat Edat del pacient.
     * @param alergia Indica si el pacient té al·lèrgia a algun medicament.
     * @param minutsSimptomes Minuts transcorreguts des de l'inici dels símptomes.
     */
    public Cardiologia(String codi, String nom, int edat, boolean alergia, int minutsSimptomes) {
        super(codi, nom, edat, alergia);
        if (minutsSimptomes < 0) {
            throw new IllegalArgumentException("Els minuts de símptomes no poden ser negatius.");
        }
        this.minutsSimptomes = minutsSimptomes;
    }

    /**
     * Calcula i assigna el grau d'urgència del pacient de cardiologia.
     * Suma al grau base 0.1 punts per cada 5 minuts complets de símptomes,
     * sense superar el màxim de 5.0.
     */
    @Override
    public void GrauUrgencia() {
        super.GrauUrgencia();
        double extra = (minutsSimptomes / 5) * 0.1;
        incrementarUrgencia(extra);
    }

    /**
     * Retorna els minuts des de l'inici dels símptomes.
     *
     * @return Minuts transcorreguts des de l'inici dels símptomes.
     */
    public int getMinutsSimptomes() {
        return minutsSimptomes;
    }

    /**
     * Modifica els minuts des de l'inici dels símptomes.
     *
     * @param minutsSimptomes Nous minuts transcorreguts.
     */
    public void setMinutsSimptomes(int minutsSimptomes) {
        if (minutsSimptomes < 0) {
            throw new IllegalArgumentException("Els minuts de símptomes no poden ser negatius.");
        }
        this.minutsSimptomes = minutsSimptomes;
    }

    /**
     * Retorna una cadena de text amb totes les dades del pacient de cardiologia.
     *
     * @return Informació del pacient en format String.
     */
    @Override
    public String toString() {
        return super.toString() + " | Especialitat: Cardiologia | Minuts símptomes: " + minutsSimptomes;
    }
    /**
     * Crea i retorna una còpia exacta d'aquest pacient de cardiologia,
     * incloent-hi el seu grau d'urgència actual.
     *
     * @return Una nova instància de Cardiologia amb les mateixes dades.
     */
    public Pacient copia(){
        Cardiologia c = new Cardiologia(this.codi, this.nom, this.edat, this.alergia, this.minutsSimptomes);
        c.grauUrgencia = this.grauUrgencia;
        return c;
    }
}