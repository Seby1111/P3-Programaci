package fitxers;

import domini.*;
import excepcions.SalaPlenaExcep;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 * Classe encarregada de gestionar l'entrada i sortida de dades mitjançant
 * fitxers de text (càrrega de proves i registre d'altes) i fitxers binaris
 * serialitzats (estat complet de la sala d'urgències).
 * 
 * @author Aleix González Pérez, Alejandro Vega
 */
public class GestioFitxers {

    /**
     * Guarda l'estat complet de la sala d'espera d'urgències en un fitxer binari serialitzat.
     * 
     * @param sala Instància de LlistaPacients amb tots els pacients actuals
     * @param nomFitxer Ruta o nom del fitxer de destinació (ex: "sala_urgencies.ser")
     */
    public static void guardarSalaSerialitzada(LlistaPacients sala, String nomFitxer) {
        try {
            ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(nomFitxer));
            out.writeObject(sala);
            out.close();
            System.out.println("Estat de la sala guardat correctament a " + nomFitxer);
        } catch (IOException e) {
            System.out.println("Error d'E/S en guardar el fitxer serialitzat: " + e.getMessage());
        }
    }

    /**
     * Carrega i recupera l'estat de la sala d'espera des d'un fitxer binari serialitzat.
     * 
     * @param nomFitxer Ruta o nom del fitxer a llegir (ex: "sala_urgencies.ser")
     * @return L'objecte LlistaPacients recuperat, o null si s'ha produït un error
     */
    public static LlistaPacients carregarSalaSerialitzada(String nomFitxer) {
        LlistaPacients salaRecuperada = null;
        try {
            ObjectInputStream in = new ObjectInputStream(new FileInputStream(nomFitxer));
            salaRecuperada = (LlistaPacients) in.readObject();
            in.close();
            System.out.println("Sala recuperada correctament des de " + nomFitxer);
        } catch (FileNotFoundException e) {
            System.out.println("Error: El fitxer serialitzat '" + nomFitxer + "' no existeix.");
        } catch (IOException e) {
            System.out.println("Error d'E/S en llegir el fitxer serialitzat: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println("Error: No s'ha trobat la definició de la classe en deserialitzar.");
        } catch (ClassCastException e) {
            System.out.println("Error: El format del fitxer no correspon a una LlistaPacients.");
        }
        return salaRecuperada;
    }

    /**
     * Afegeix les dades d'un pacient que surt de la sala d'espera per entrar a tractament
     * al final d'un fitxer de text (mode append).
     * 
     * @param p Pacient més urgent extret de la llista
     * @param nomFitxer Nom del fitxer de text on es registren els pacients atesos (ex: "atesos.txt")
     */
    public static void guardarPacientAtesText(Pacient p, String nomFitxer) {
        if (p == null) {
            return;
        }
        try {
            // El segon paràmetre 'true' obre el fitxer en mode afegir (append) per no esborrar els anteriors
            BufferedWriter bw = new BufferedWriter(new FileWriter(nomFitxer, true));
            bw.write(p.toString());
            bw.newLine();
            bw.close();
            System.out.println("Dades del pacient guardades al fitxer de text: " + nomFitxer);
        } catch (IOException e) {
            System.out.println("Error en escriure el pacient al fitxer de text: " + e.getMessage());
        }
    }

    /**
     * Llegeix pacients des d'un fitxer de text separats per punt i coma (;) i els afegeix a la sala.
     * Format esperat per línia:
     * ESPECIALITAT;CODI;NOM;EDAT;ALERGIA;DADA_ESPECIFICA_1[;DADA_ESPECIFICA_2]
     * 
     * @param sala LlistaPacients on s'afegiran els pacients carregats
     * @param nomFitxer Nom del fitxer de text d'entrada (ex: "pacients.txt")
     */
    public static void carregarPacientsText(LlistaPacients sala, String nomFitxer) {
        int carregats = 0;
        try {
            BufferedReader br = new BufferedReader(new FileReader(nomFitxer));
            String linia = br.readLine();

            while (linia != null) {
                linia = linia.trim();
                if (!linia.isEmpty() && !linia.startsWith("#")) {
                    try {
                        Pacient p = parsejarLiniaPacient(linia);
                        if (p != null) {
                            sala.afegirPacient(p);
                            carregats++;
                        } else {
                            System.out.println("Avís: Especialitat desconeguda ignorada: " + linia);
                        }
                    } catch (SalaPlenaExcep e) {
                        System.out.println("Avís: " + e.getMessage() + " S'atura la càrrega del fitxer.");
                        break;
                    } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
                        System.out.println("Línia amb format incorrecte ignorada: " + linia);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Avís: Pacient ignorat (" + e.getMessage() + "): " + linia);
                    }
                }
                linia = br.readLine();
            }
            br.close();
            System.out.println("S'han carregat " + carregats + " pacients des de " + nomFitxer);
        } catch (FileNotFoundException e) {
            System.out.println("Error: El fitxer de text '" + nomFitxer + "' no s'ha trobat.");
        } catch (IOException e) {
            System.out.println("Error d'E/S en llegir el fitxer de text: " + e.getMessage());
        }
    }

    /**
     * Mètode auxiliar privat que converteix una línia de text delimitada per ';'
     * en la subclasse de Pacient corresponent.
     *
     * @param linia Línia de text amb les dades del pacient separades per ';'.
     * @return Instància del Pacient creat, o null si l'especialitat no és reconeguda.
     */
    private static Pacient parsejarLiniaPacient(String linia) {
        String[] dades = linia.split(";");
        String tipus = dades[0].trim();
        String codi = dades[1].trim();
        String nom = dades[2].trim();
        int edat = Integer.parseInt(dades[3].trim());
        boolean alergia = Boolean.parseBoolean(dades[4].trim());

        if (tipus.equalsIgnoreCase("Ginecologia")) {
            boolean primerFill = Boolean.parseBoolean(dades[5].trim());
            boolean diabetis = Boolean.parseBoolean(dades[6].trim());
            return new Ginecologia(codi, nom, edat, alergia, primerFill, diabetis);
        } else if (tipus.equalsIgnoreCase("Traumatologia")) {
            String zonaLesio = dades[5].trim();
            return new Traumatologia(codi, nom, edat, alergia, zonaLesio);
        } else if (tipus.equalsIgnoreCase("Cardiologia")) {
            int minuts = Integer.parseInt(dades[5].trim());
            return new Cardiologia(codi, nom, edat, alergia, minuts);
        } else if (tipus.equalsIgnoreCase("Altres")) {
            String explicacio = dades[5].trim();
            return new Altres(codi, nom, edat, alergia, explicacio);
        }
        return null;
    }
}