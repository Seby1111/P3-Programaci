package excepcions;

/**
 * Excepció pròpia verificada que es llança quan s'intenta afegir un pacient
 * a la sala d'espera d'urgències i aquesta ja té els 30 pacients màxims.
 * 
 * @author Aleix González Pérez, Alejandro Vega
 */
public class SalaPlenaExcep extends Exception {
    private static final long serialVersionUID = 1L;

    /**
     * Constructor per defecte amb missatge
     */
    public SalaPlenaExcep() {
        super("La sala d'espera d'urgències és plena (màxim 30 pacients).");
    }

    /**
     * Constructor que indica el nom del pacient que no ha pogut entrar.
     * 
     * @param nomPacient Nom del pacient rebutjat
     */
    public SalaPlenaExcep(String nomPacient) {
        super("No es pot afegir el pacient " + nomPacient + " perquè la sala d'espera és plena.");
    }
}