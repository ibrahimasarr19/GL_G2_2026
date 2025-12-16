public class AssuranceAuto extends Assurance{

    private String immat;
    private int puissance;
    private int bonus;

    public AssuranceAuto(String nomClient, double montant, String immat, int puissance, int bonus) {
        super(nomClient, montant);
        this.immat = immat;
        this.puissance = puissance;
        this.bonus = bonus;
    }

    @Override
    public double calculPrime() {
        return montant * (1 + puisance * 0,5) *(bonusMalus/100);
    }

    @Override
    public String getTypeAssurance() {
        return "AssuranceAutomobile";
    }
}
