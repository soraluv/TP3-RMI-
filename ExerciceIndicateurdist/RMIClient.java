package ExerciceIndicateurdist;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Date;
import java.util.List;
import java.util.Map;

public class RMIClient {
    public static void main(String[] args) {
        try {
            // connexion 
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            IKPIService service = (IKPIService) registry.lookup("kpiservice");

            //  ajouter quelques données pour faire le test
            service.addSale(new Sale("S001", "ordinateur", "nord", 1200.50, new Date()));
            service.addSale(new Sale("S002", "souris", "sud", 25.00, new Date()));
            service.addSale(new Sale("S003", "ordinateur", "sud", 1150.00, new Date()));
            service.addSale(new Sale("S004", "clavier", "est", 45.00, new Date()));

            System.out.println("Voici les résultats des analyses");

            // chiffre d'affaires total
            System.out.println("chiffre d'affaires total : " + service.getTotalRevenue() + " dh");

            // chiffre d'affaires par région
            Map<String, Double> caParRegion = service.getRevenueByRegion();
            System.out.println("chiffre d'affaire par région : " + caParRegion);

            // le produit le plus vendu
            System.out.println("produit le plus vendu : " + service.getMostSoldProduct());

            // les ventes supérieures à 1000 dh
            List<Sale> topSales = service.getSalesAbove(1000.0);
            System.out.println("ventes > 100dh: " + topSales.size() + " vente(s)");
            topSales.forEach(System.out::println);

        } catch (Exception e) {
            System.err.println("erreur Client : " + e.getMessage());
            e.printStackTrace();
        }
    }
}