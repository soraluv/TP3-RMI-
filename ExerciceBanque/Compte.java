package ExerciceBanque;

public class Compte {
    private int solde;
    private String proprietaire;

    public Compte(int solde, String proprietaire) {
        this.solde = solde;
        this.proprietaire = proprietaire;
    }

    public int getSolde() {
        return solde;
    }

    public String getProprietaire() {
        return proprietaire;
    }
}