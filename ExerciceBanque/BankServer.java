package ExerciceBanque;

import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;
import java.util.List;

public class BankServer {
    public static void main(String[] args) {
        try {
            LocateRegistry.createRegistry(1099);
            System.out.println("Registre RMI démarrr sur le port 1099");
            RemoteBank b = new RemoteBank();

            b.remplirComptes(List.of(
                new Compte(3000, "ahmed"), 
                new Compte(5000, "sara")
            ));

            Naming.rebind("rmi://localhost:1099/mabank", b);
            
            System.out.println("Serveur pret");

        } catch (Exception e) {
            System.err.println("Erreur");
            e.printStackTrace();
        }
    }
}
