import java.util.Scanner;
public class main{
    private static final String FITXER_TEXT = "pacients.txt";
    private static final String FITXER_ATESOS = "atesos.txt";
    private static final String FITXER_SERIALITZAT = "sala_urgencies.ser";
    public static void main(String[] args) {
        Scanner teclat = new Scanner(System.in);
        LlistaPacients sala = new LlistaPacients();
        int opcio;
        do{
            mostrarMenu();
            opcio = llegirEnter(teclat, "Tria una opció");
            switch (opcio) {
                case 1:
                    afegirPacientTeclat(sala, teclat);
                    break;
                
            }
            
        } while (opcio != 0);
        teclat.close();
    }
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
    private static void afegirPacientTeclat(LlistaPacients sala, Scanner teclat){
        int tipus;
        do{

        }while ((tipus >0) && (tipus <= 4));

    }
}

