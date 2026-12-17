package main;

import domini.*;
import excepcions.SalaPlenaExcep;
import fitxers.GestioFitxers;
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
                case 3:
                    incrementarGrauUrgTots(teclat, sala);
                break;
                case 4:
                    treurePacientMesUrgent(sala);
                break;
                case 5:
                    GestioFitxers.guardarSalaSerialitzada(sala, FITXER_SERIALITZAT);
                break;
                case 6:
                   sala = carregarSala(sala);
                break;
                case 7:
                    carregarPacientsFitxer(sala);
                break;
                case 8:
                    mostrarTotsElsPacients(sala);
                break;
                case 9:
                    menuConsultes(teclat, sala);
                break;
                case 0:
                    System.out.println("Fins Aviat!");
                break;
                default:
                    System.out.println("Opción no vàlida");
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
    System.out.println("5. Guardar sala ");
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
    private static int llegirEnterNoNegatiu(Scanner teclat, String missatge){
        while (true) {
            int valor = llegirEnter(teclat, missatge);
            if (valor >= 0) {
                return valor;
            }
            System.out.println("Error: El valor no pot ser negatiu.");
        }
    }
    /**
     * Llegeix un número real per teclat controlant que el format sigui vàlid.
     *
     * @param teclat Scanner per llegir l'entrada de l'usuari.
     * @param missatge Text que es mostra abans de llegir el valor.
     * @return El número real (double) introduït per l'usuari.
     */
    private static double llegirDouble(Scanner teclat, String missatge){
        while(true){
            System.out.println(missatge);
            try{
                return Double.parseDouble(teclat.nextLine().trim());
            }catch(NumberFormatException e){
                System.out.println("Error: Introdueix un número vàlid");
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
        String codi = sc.nextLine().trim();
        if (sala.cercarPerCodi(codi) != null) {
            System.out.println("Error: Ja existeix un pacient amb el codi " + codi + ".");
            return;
        }

        System.out.println("Nom: ");
        String nom = sc.nextLine();

        int edat = llegirEnterNoNegatiu(sc, "Edat: ");

        System.out.println("Té al·lèrgia? (S/N): ");
        Boolean alergia = sc.nextLine().equalsIgnoreCase("s");
        int tipus = llegirEnter(sc, "Quina especialitat té: \n 1. Cardiologia \n 2. Traumatologia \n 3. Ginecologia \n 4. Altres \n");
        switch (tipus) {
            case 1: //Cardiologia
                int minuts = llegirEnterNoNegatiu(sc, "Minuts transcorreguts des de l'inici dels símptomes: ");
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
                } catch(SalaPlenaExcep | IllegalArgumentException e){
                    System.out.println(e.getMessage());
                }
                
    
        
    }
    /**
     * Demana el codi d'un pacient per teclat, li calcula i assigna el grau d'urgència
     * (cribratge) i mostra el resultat per pantalla.
     *
     * @param sc Scanner per llegir el codi del pacient.
     * @param sala Llista de pacients de la sala d'espera.
     */
    private static void asignarGrauUrgencia(Scanner sc, LlistaPacients sala){
        System.out.println("Quin és el codi del pacient? ");
        String codi = sc.nextLine();
        Boolean assignat = sala.assignarGrauUrgencia(codi);
        if (assignat) {
            System.out.println("El grau s'ha assignat correctament. \n" );
            Pacient p = sala.cercarPerCodi(codi);
            System.out.println("El grau d'urgència del pacient " + codi + " és: " + String.format("%.2f", p.getGrauUrgencia()));
        } else{
            System.out.println("Pacient amb el codi " + codi + " NO trobat");
        }
    }

    /**
     * Demana una quantitat de punts per teclat i incrementa el grau d'urgència
     * de tots els pacients que hi ha a la sala d'espera.
     *
     * @param sc Scanner per llegir els punts a incrementar.
     * @param sala Llista de pacients de la sala d'espera.
     */
    private static void incrementarGrauUrgTots(Scanner sc, LlistaPacients sala){
        if(sala.esBuida()){
            System.out.println("La sala es buida, no podem incrementar. ");
        }else{
            Double punts = llegirDouble(sc, "Digues els punts que vols incrementar a tots els pacients:");
            try{
                sala.incrementarUrgenciaTots(punts);
                System.out.println("Punts incrementats correctament. ");
                
            } catch(IllegalArgumentException e){
                System.out.println(e.getMessage());
            }
        }

    }

    /**
     * Extreu el pacient més urgent de la sala d'espera, mostra les seves dades per pantalla
     * i les guarda al fitxer de text de pacients atesos.
     *
     * @param sala Llista de pacients de la sala d'espera.
     */
    private static void treurePacientMesUrgent(LlistaPacients sala){
        Pacient p = sala.treureMesUrgent();
        if (p != null) {
            System.out.println("Pacient eliminat de la sala correctament, dades del pacient: " + p);
            GestioFitxers.guardarPacientAtesText(p, FITXER_ATESOS);
        } else{
            System.out.println("La sala és buida");
        }

    }
    /**
     * Carrega l'estat de la sala d'espera des del fitxer serialitzat.
     * Si no es pot carregar, manté la sala actual sense modificar-la.
     *
     * @param salaActual Llista de pacients actual abans de carregar.
     * @return La sala carregada del fitxer, o la sala actual si hi ha hagut un error.
     */
    private static LlistaPacients carregarSala(LlistaPacients salaActual){
        LlistaPacients salaCarregada = GestioFitxers.carregarSalaSerialitzada(FITXER_SERIALITZAT);
        if (salaCarregada != null){
            return salaCarregada;
        } else{ return salaActual;}
    }
    /**
     * Carrega els pacients de prova des del fitxer de text i els afegeix a la sala d'espera.
     *
     * @param sala Llista de pacients de la sala d'espera.
     */
    private static void carregarPacientsFitxer(LlistaPacients sala) {
        GestioFitxers.carregarPacientsText(sala, FITXER_TEXT);
    }

    /**
     * Mostra per pantalla totes les dades de tots els pacients que hi ha actualment
     * a la sala d'espera d'urgències.
     *
     * @param sala Llista de pacients de la sala d'espera.
     */
    private static void mostrarTotsElsPacients(LlistaPacients sala) {
        if (sala.esBuida()) {
            System.out.println("La sala d'espera és buida.");
        } else {
            Pacient[] pacients = sala.getPacients();
            System.out.println("\n--- PACIENTS A LA SALA D'ESPERA (" + pacients.length + ") ---");
            for (int i = 0; i < pacients.length; i++) {
                System.out.println((i + 1) + ". " + pacients[i]);
            }
        }
    }
    
        /**
     * Mostra el submenú de consultes i executa la consulta triada per l'usuari
     * sobre els pacients actuals de la sala d'espera.
     *
     * @param sc Scanner per llegir l'entrada de l'usuari.
     * @param sala Llista de pacients de la sala d'espera.
     */
    private static void menuConsultes(Scanner sc, LlistaPacients sala) {
        int opcio;
        do {
            System.out.println("\n--- CONSULTES ---");
            System.out.println("1. Quants pacients hi ha d'una especialitat");
            System.out.println("2. Grau d'urgència més alt d'una especialitat");
            System.out.println("3. Quants pacients amb al·lèrgies hi ha a la sala");
            System.out.println("4. Quantes dones hi ha amb diabetis gestacional");
            System.out.println("5. Quants pacients de cardiologia amb més de X minuts de símptomes");
            System.out.println("0. Tornar al menú principal");

            opcio = llegirEnter(sc, "Tria una consulta: ");

            switch (opcio) {
                case 1:
                    System.out.println("Introdueix l'especialitat (cardiologia, traumatologia, ginecologia, altres): ");
                    String esp1 = sc.nextLine();
                    int totalEsp = sala.comptarPerEspecialitat(esp1);
                    System.out.println("Hi ha " + totalEsp + " pacients de " + esp1 + ".");
                    break;

                case 2:
                    System.out.println("Introdueix l'especialitat (cardiologia, traumatologia, ginecologia, altres): ");
                    String esp2 = sc.nextLine();
                    double maxGrau = sala.grauUrgenciaMesAltEspecialitat(esp2);
                    if (maxGrau == -1.0) {
                        System.out.println("No hi ha cap pacient de l'especialitat " + esp2 + ".");
                    } else {
                        System.out.println("El grau d'urgència més alt de " + esp2 + " és: " + String.format("%.2f", maxGrau));
                    }
                    break;

                case 3:
                    int ambAlergia = sala.comptarPacientsAmbAlergia();
                    System.out.println("Hi ha " + ambAlergia + " pacients amb al·lèrgies a la sala.");
                    break;

                case 4:
                    int diabetis = sala.comptarDonesDiabetisGestacional();
                    System.out.println("Hi ha " + diabetis + " dones amb diabetis gestacional.");
                    break;

                case 5:
                    int minuts = llegirEnterNoNegatiu(sc, "A partir de quants minuts de símptomes vols buscar? ");
                    int cardioMinuts = sala.comptarCardiologiaMesMinuts(minuts);
                    System.out.println("Hi ha " + cardioMinuts + " pacients de cardiologia amb més de " + minuts + " minuts.");
                    break;

                case 0:
                    System.out.println("Tornant al menú principal...");
                    break;

                default:
                    System.out.println("Opció de consulta no vàlida.");
                    break;
            }
        } while (opcio != 0);
    }
}   
