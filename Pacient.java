import java.io.Serializable;

public abstract class Pacient implements Serializable {
    private static final long serialVersionUID = 1L;

    protected String codi;
    protected String nom;
    protected int edat;
    protected boolean alergia;
    protected double grauUrgencia;

    public Pacient(String codi, String nom, int edat, boolean alergia) {
        this.codi = codi;
        this.nom = nom;
        this.edat = edat;
        this.alergia = alergia;
        this.grauUrgencia = 0.0;
    }
    public abstract Pacient copia();

    public void GrauUrgencia() {
        double grau = edat / 20.0;
        if (grau > 5.0) {
            grau = 5.0;
        }
        this.grauUrgencia = grau;
    }

    public void incrementarUrgencia(double x) {
        this.grauUrgencia += x;
        if (this.grauUrgencia > 5.0) {
            this.grauUrgencia = 5.0;
        }
    }

    public String getCodi() {
        return codi;
    }

    public String getNom() {
        return nom;
    }

    public int getEdat() {
        return edat;
    }

    public boolean getAlergia() {
        return alergia;
    }

    public double getGrauUrgencia() {
        return grauUrgencia;
    }

    public String toString() {
        return "Codi: " + codi + " | Nom: " + nom + " | Edat: " + edat +
                " | Al·lèrgia: " + alergia +
                " | Grau Urgència: " + grauUrgencia;
    }

}