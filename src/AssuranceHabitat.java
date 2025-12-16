public class AssuranceHabitat implements Assurance{

    private String adresse;
    private double superficie;
    private boolean zoneRisque;


    public AssuranceHabitat(String adresse, double superficie, boolean zoneRisque) {
        this.adresse = adresse;
        this.superficie = superficie;
        this.zoneRisque = zoneRisque;
    }

    @Override
    public double calculPrime() {
        return montant * (1 +superficie/1000) * (zoneRisque ? 1.3 : 1.0);
    }

    @Override
    public String getTypeAssurance() {
        return "Assurance Habitation";
    }
}
