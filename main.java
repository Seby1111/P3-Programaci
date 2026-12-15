import java.util.Scanner;

/**
 * Classe principal de l'aplicació de gestió de la sala d'espera d'urgències.
 * S'encarrega de la interacció amb l'usuari mitjançant un menú per consola.
 */
public class main{
    private static final String FITXER_TEXT = "pacients.txt";
    private static final String FITXER_ATESOS = "atesos.txt";
    private static final String FITXER_SERIALITZAT = "sala_urgencies.ser";

    /**
     * Punt d'entrada de l'aplicació. Executa el bucle del menú principal
     * fins que l'usuari tria l'opció de sortir.
     *
     * @param args Arguments de línia de comandes (no utilitzats).
     */
    public static void main(String[] args) {
        Scanner teclat = new Scanner(System.in);
        LlistaPacients sala = new LlistaPacients();
        int opcio;
        do{
            mostrarMenu();
            opcio = llegirEnter(teclat, "Tria una opció");
            switch (opcio) {
                case 1:
                        afegirNouPacient(teclat, sala);
                    break;
                case 2:
                    asignarGrauUrgencia(teclat, sala);
                break;
                
            }
            
        } while (opcio != 0);
        teclat.close();
    }

    /**
     * Mostra per pantalla les opcions disponibles del menú principal.
     */
    private static void mostrarMenu(){
    System.out.println("\n ___GESTIÓ SALA D'ESPERA D'URGÈNCIES___");
    System.out.println("1. Afegir nou pacient");
    System.out.println("2. Assignar grau d'urgència (cribratge)");
    System.out.println("3. Incrementar grau d'urgència a tots");
    System.out.println("4. Treure pacient més urgent");
    System.out.println("5. Guardar sala )");
    System.out.println("6. Carregar sala");
    System.out.println("7. Carregar pacients des de fitxer de text");
    System.out.println("8. Mostrar tots els pacients");
    System.out.println("9. Consultes");
    System.out.println("0. Sortir");
    }

    /**
     * Llegeix un número enter per teclat controlant que el format sigui vàlid.
     *
     * @param teclat Scanner per llegir l'entrada de l'usuari.
     * @param missatge Text que es mostra abans de llegir el valor.
     * @return El número enter introduït per l'usuari.
     */
    private static int llegirEnter(Scanner teclat, String missatge){
        while (true) {
            System.out.println(missatge);
            try{
                return Integer.parseInt(teclat.nextLine().trim());
            } catch (NumberFormatException e){
                System.out.println("Error: Introdueix un número enter vàlid");
            }
        }

    }

    /**
     * Recull les dades d'un nou pacient per teclat segons la seva especialitat
     * i l'afegeix a la sala d'espera d'urgències.
     *
     * @param sc Scanner per llegir les dades per teclat.
     * @param sala Llista de pacients de la sala d'espera on s'afegeix el pacient.
     */
    private static void afegirNouPacient(Scanner sc, LlistaPacients sala){
        Pacient nouPacient = null;
        System.out.println("Codi: ");
        String codi = sc.nextLine();

        System.out.println("Nom: ");
        String nom = sc.nextLine();

        System.out.println("Edat: ");
        int edat = llegirEnter(sc, "Edat: ");

        System.out.println("Té al·lèrgia? (S/N): ");
        Boolean alergia = sc.nextLine().equalsIgnoreCase("s");
        System.out.println("Quina especialitat té: \n 1. Cardiologia \n 2. Traumatologia \n 3. Ginecologia \n 4. Altres \n");
        int tipus = Integer.parseInt(sc.nextLine());
        switch (tipus) {
            case 1: //Cardiologia
                System.out.println("Minuts transcorreguts des de l'inici dels símptomes: ");
                int minuts = Integer.parseInt(sc.nextLine());
                nouPacient = new Cardiologia(codi, nom, edat, alergia, minuts);
            break;
            
            case 2: //Traumatologia
                System.out.println("Zona de la lesió: ");
                String zona = sc.nextLine();
                nouPacient = new Traumatologia(codi, nom, edat, alergia, zona);
            break;
            case 3: //Ginecologia
                System.out.println("És el primer fill: (s/n)");
                Boolean primerFill = sc.nextLine().equalsIgnoreCase("s");
                System.out.println("Tens diabetis gestacional (s/n): ");
                Boolean diabetis = sc.nextLine().equalsIgnoreCase("s");
                nouPacient = new Ginecologia(codi, nom, edat, alergia, primerFill, diabetis );
            break;
            case 4:
                System.out.println("Explicació: ");
                String explicacio = sc.nextLine();
                nouPacient = new Altres(codi, nom, edat, alergia, explicacio);
                break;
            default:
                System.out.print("Especialitat no vàlida");
                return;

        }
                try{
                    sala.afegirPacient(nouPacient);
                    System.out.println("Pacient afegit correctament");
                } catch(SalaPlenaExcep e){
                    System.out.println(e.getMessage());
                }
                
    
        
    }
    private static void asignarGrauUrgencia(Scanner sc, LlistaPacients sala){
        System.out.println("Quin és el codi del pacient? ");
        String codi = sc.nextLine();
        Boolean assignat = sala.assignarGrauUrgencia(codi);
        if (assignat) {
            System.out.println("El grau s'ha assignat correctament. \n" );
            Pacient p = sala.cercarPerCodi(codi);
            System.out.println("El grau d'urgència del pacient " + codi + "és: " + p.getGrauUrgencia());
        } else{
            System.out.println("Pacient amb el codi " + codi + " NO trobat");
        }
    }
    private static void incrementarGrauUrgTots(Scanner sc, LlistaPacients sala){
        
    }
}   
