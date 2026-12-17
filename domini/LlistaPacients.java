package domini;

import excepcions.SalaPlenaExcep;
import java.io.Serializable;

/**
 * Classe que gestiona la llista de pacients a la sala d'espera d'urgències
 * mitjançant un array estàtic (sense utilitzar col·leccions de Java com ArrayList).
 */
public class LlistaPacients implements Serializable {
    private static final long serialVersionUID = 1L;

    /** Capacitat màxima de la sala d'espera d'urgències. */
    public static final int CAPACITAT_MAXIMA = 30;

    private Pacient[] llista;
    private int numElements;

    /**
     * Constructor per defecte. Inicialitza la llista buida amb capacitat per a 30 pacients.
     */
    public LlistaPacients() {
        this.llista = new Pacient[CAPACITAT_MAXIMA];
        this.numElements = 0;
    }

    /**
     * Retorna el nombre actual de pacients a la sala d'espera.
     *
     * @return Nombre de pacients actuals.
     */
    public int getNumElements() {
        return numElements;
    }

    /**
     * Indica si la sala d'espera és buida.
     *
     * @return true si no hi ha cap pacient, false en cas contrari.
     */
    public boolean esBuida() {
        return numElements == 0;
    }

    /**
     * Indica si la sala d'espera ha arribat a la seva capacitat màxima.
     *
     * @return true si hi ha 30 pacients, false en cas contrari.
     */
    public boolean esPlena() {
        return numElements >= CAPACITAT_MAXIMA;
    }


    /**
     * Afegeix un nou pacient a la sala d'espera.
     *
     * @param p Pacient a afegir.
     * @throws SalaPlenaExcep Si la sala ja té 30 pacients.
     * @throws IllegalArgumentException Si el pacient és null o el seu codi ja existeix.
     */
    public void afegirPacient(Pacient p) throws SalaPlenaExcep {
        if (p == null) {
            throw new IllegalArgumentException("El pacient no pot ser null.");
        }
        if (cercarPerCodi(p.getCodi()) != null) {
            throw new IllegalArgumentException("Ja existeix un pacient amb el codi " + p.getCodi() + ".");
        }
        if (esPlena()) {
            throw new SalaPlenaExcep();
        }
        llista[numElements] = p.copia();
        numElements++;
    }

    /**
     * Cerca un pacient a la llista pel seu codi identificador.
     *
     * @param codi Codi identificador del pacient.
     * @return El pacient trobat, o null si no existeix a la llista.
     */
    public Pacient cercarPerCodi(String codi) {
        int i = 0;
        boolean trobat = false;
        while (i < numElements && !trobat) {
            if (llista[i].getCodi().equalsIgnoreCase(codi)) {
                trobat = true;
            } else {
                i++;
            }
        }
        if (trobat) {
            return llista[i];
        } else {
            return null;
        }
    }

    /**
     * Assigna (calcula) el grau d'urgència al pacient amb el codi indicat.
     *
     * @param codi Codi del pacient al qual se li fa el cribratge.
     * @return true si s'ha trobat el pacient i s'ha calculat el grau, false si no existeix.
     */
    public boolean assignarGrauUrgencia(String codi) {
        Pacient p = cercarPerCodi(codi);
        if (p == null) {
            return false;
        }
        p.GrauUrgencia();
        return true;
    }

    /**
     * Incrementa el grau d'urgència a tots els pacients de la sala.
     *
     * @param punts Quantitat de punts a sumar a cada pacient (ha de ser >= 0).
     * @throws IllegalArgumentException Si els punts són negatius.
     */
    public void incrementarUrgenciaTots(double punts) {
        if (punts < 0) {
            throw new IllegalArgumentException("L'increment d'urgència no pot ser negatiu.");
        }
        for (int i = 0; i < numElements; i++) {
            llista[i].incrementarUrgencia(punts);
        }
    }

    /**
     * Extreu i elimina de la llista el pacient amb el grau d'urgència més alt.
     * En cas d'empat, es queda amb el que va arribar abans.
     *
     * @return El pacient més urgent, o null si la sala és buida.
     */
    public Pacient treureMesUrgent() {
        if (esBuida()) {
            return null;
        }

        int posMax = 0;
        for (int i = 1; i < numElements; i++) {
            if (llista[i].getGrauUrgencia() > llista[posMax].getGrauUrgencia()) {
                posMax = i;
            }
        }

        Pacient mesUrgent = llista[posMax];

        // Desplacem a l'esquerra per no deixar forats (null) i mantenir l'ordre d'arribada
        for (int i = posMax; i < numElements - 1; i++) {
            llista[i] = llista[i + 1];
        }
        llista[numElements - 1] = null;
        numElements--;

        return mesUrgent;
    }

    /**
     * Retorna un array amb una còpia de tots els pacients actuals (sense posicions null)
     * perquè el programa principal els pugui mostrar per pantalla.
     *
     * @return Array de mida exacta amb els pacients de la sala.
     */
    public Pacient[] getPacients() {
        Pacient[] copia = new Pacient[numElements];
        for (int i = 0; i < numElements; i++) {
            copia[i] = llista[i];
        }
        return copia;
    }

    /**
     * Retorna el pacient que ocupa una posició concreta de la llista.
     *
     * @param pos Índex dins la llista (entre 0 i numElements - 1).
     * @return El pacient en aquella posició.
     * @throws IndexOutOfBoundsException Si la posició no és vàlida.
     */
    public Pacient getPacient(int pos) {
        if (pos < 0 || pos >= numElements) {
            throw new IndexOutOfBoundsException("Posició fora de rang: " + pos);
        }
        return llista[pos];
    }



    /**
     * Mètode auxiliar per comprovar si un pacient pertany a una especialitat indicada per text.
     *
     * @param p Pacient a comprovar.
     * @param especialitat Nom de l'especialitat ("cardiologia", "traumatologia", "ginecologia", "altres").
     * @return true si el pacient és d'aquella especialitat, false en cas contrari.
     */
    private boolean esDeEspecialitat(Pacient p, String especialitat) {
        if (especialitat == null) {
            return false;
        }
        String esp = especialitat.trim().toLowerCase();
        switch (esp) {
            case "cardiologia":
                return p instanceof Cardiologia;
            case "traumatologia":
                return p instanceof Traumatologia;
            case "ginecologia":
                return p instanceof Ginecologia;
            case "altres":
                return p instanceof Altres;
            default:
                return false;
        }
    }

    /**
     * Consulta 1: Compta quants pacients hi ha d'una especialitat concreta.
     *
     * @param especialitat Nom de l'especialitat.
     * @return Nombre de pacients d'aquesta especialitat.
     */
    public int comptarPerEspecialitat(String especialitat) {
        int comptador = 0;
        for (int i = 0; i < numElements; i++) {
            if (esDeEspecialitat(llista[i], especialitat)) {
                comptador++;
            }
        }
        return comptador;
    }

    /**
     * Consulta 2: Obté el grau d'urgència més alt d'una especialitat concreta.
     *
     * @param especialitat Nom de l'especialitat.
     * @return El grau d'urgència més alt trobat, o -1.0 si no hi ha cap pacient d'aquesta especialitat.
     */
    public double grauUrgenciaMesAltEspecialitat(String especialitat) {
        double maxGrau = -1.0;
        for (int i = 0; i < numElements; i++) {
            if (esDeEspecialitat(llista[i], especialitat)) {
                if (llista[i].getGrauUrgencia() > maxGrau) {
                    maxGrau = llista[i].getGrauUrgencia();
                }
            }
        }
        return maxGrau;
    }

    /**
     * Consulta 3: Compta quants pacients amb al·lèrgies hi ha a la sala.
     *
     * @return Nombre de pacients amb al·lèrgia a algun medicament.
     */
    public int comptarPacientsAmbAlergia() {
        int comptador = 0;
        for (int i = 0; i < numElements; i++) {
            if (llista[i].getAlergia()) {
                comptador++;
            }
        }
        return comptador;
    }

    /**
     * Consulta 4: Compta quantes dones hi ha amb diabetis gestacional.
     *
     * @return Nombre de pacients de ginecologia amb diabetis gestacional.
     */
    public int comptarDonesDiabetisGestacional() {
        int comptador = 0;
        for (int i = 0; i < numElements; i++) {
            if (llista[i] instanceof Ginecologia) {
                Ginecologia g = (Ginecologia) llista[i];
                if (g.isDiabetisGestacional()) {
                    comptador++;
                }
            }
        }
        return comptador;
    }

    /**
     * Consulta 5: Compta quants pacients de cardiologia han arribat amb més de X minuts
     * des de l'inici dels símptomes.
     *
     * @param minuts Llindar de minuts a superar (estrictament major que X).
     * @return Nombre de pacients de cardiologia que superen els minuts indicats.
     */
    public int comptarCardiologiaMesMinuts(int minuts) {
        int comptador = 0;
        for (int i = 0; i < numElements; i++) {
            if (llista[i] instanceof Cardiologia) {
                Cardiologia c = (Cardiologia) llista[i];
                if (c.getMinutsSimptomes() > minuts) {
                    comptador++;
                }
            }
        }
        return comptador;
    }
    /**
     * Retorna una representació en format text de tots els pacients que hi ha
     * actualment a la sala d'espera.
     *
     * @return Cadena amb les dades de tots els pacients, o un avís si la sala és buida.
     */
    public String toString(){
        String resultat = "";
        if (numElements == 0){
            resultat = "La sala d'espera està buida";
        }
        else{
            for (int i = 0; i < numElements; i++) {
                resultat += llista[i].toString() + "\n";
            }
        }
        return resultat;
    }
}