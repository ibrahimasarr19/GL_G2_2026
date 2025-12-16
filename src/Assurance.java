public abstract class Assurance {
   protected String nomClient;
    protected String numero;
    protected double montant;

    private static int compteur = 0;

    public Assurance(String nomClient, double montant) {
        this.nomClient = nomClient;
        this.montant = montant;
        numero = getGenerateNumero();
    }

    public String getNomClient() {
        return nomClient;
    }

    public String getNumero() {
        return numero;
    }

    public double getMontant() {
        return montant;
    }

    private String getGenerateNumerique() {
        return String.format("ASS%04d",compteur++);
    }

    public abstract double calculPrime();
    public abstract String getTypeAssurance();

    public double calculCoutTotal(int a){
        return calculPrime()*a;
    }

    public static int getCompteur(){
        return compteur;
    }
    @Override
    public String toString() {
        return "Assurance{" +
                "nomClient='" + nomClient + '\'' +
                ", numero='" + numero + '\'' +
                ", montant=" + montant +
                '}';
    }
}
