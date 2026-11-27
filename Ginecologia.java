public class Ginecologia extends Pacient{
    private static final long serialVersionUID = 1L;
    
    private boolean primerfill;
    private boolean diabetisgest;


    public Ginecologia(String codi, String nom, int edat, boolean alergia, boolean primerfill, boolean diabetisgest) {
        super(codi, nom, edat, alergia); // crida a lo del pare i iniciialitza, i de pas el grau durgencia tb
        this.primerfill = primerfill;
        this.diabetisgest = diabetisgest;
    }



    public void assignarGrauUrgencia() {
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

    public boolean isPrimerFill() {
        return primerfill;
    }

    public boolean isDiabetisGestacional() {
        return diabetisgest;
    }






}