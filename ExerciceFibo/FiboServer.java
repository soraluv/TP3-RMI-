package ExerciceFibo;
import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class FiboServer {
    public static void main(String[] args) {
        try {
            LocateRegistry.createRegistry(1099);
            FibonacciImp f = new FibonacciImp();
            Naming.rebind("FiboService", f);
            System.out.println("Le serveur pour calculer la suite fibonacci est pret ");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}