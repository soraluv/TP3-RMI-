package ExerciceIndicateurdist;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class RMIServer {
    public static void main(String[] args) {
        try {
            IKPIService service = new KPIServiceImpl();
            Registry registry = LocateRegistry.createRegistry(1099);
            registry.rebind("kpiservice", service);
            
            System.out.println("serveur de KPI est demaree");
        } catch (Exception e) {
            System.err.println("erreur Serveur : " + e.getMessage());
            e.printStackTrace();
        }
    }
}