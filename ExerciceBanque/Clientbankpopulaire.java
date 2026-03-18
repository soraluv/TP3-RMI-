package ExerciceBanque;

import java.rmi.Naming;
public class Clientbankpopulaire {
    public static void main(String[] args) {
        try {
            RemoteBanque bp = (RemoteBanque) Naming.lookup("rmi://localhost:1099/mabank");
            System.out.println("Le proprietaire 1 : " + bp.getProprietaire(1));
            System.out.println("Le Solde 1 : " + bp.getSolde(1));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
} 
