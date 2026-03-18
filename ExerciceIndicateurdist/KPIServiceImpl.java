package ExerciceIndicateurdist;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.*;
import java.util.stream.Collectors;

public class KPIServiceImpl extends UnicastRemoteObject implements IKPIService {
    private List<Sale> sales;

    public KPIServiceImpl() throws RemoteException {
        super();
        this.sales = new ArrayList<>();
    }

    @Override
    public synchronized void addSale(Sale sale) throws RemoteException {
        sales.add(sale);
    }

    @Override
    public double getTotalRevenue() throws RemoteException {
        return sales.stream().mapToDouble(Sale::getAmount).sum();
    }

    @Override
    public Map<String, Double> getRevenueByRegion() throws RemoteException {
        return sales.stream().collect(Collectors.groupingBy(
                Sale::getRegion, 
                Collectors.summingDouble(Sale::getAmount)
        ));
    }

    @Override
    public String getMostSoldProduct() throws RemoteException {
        return sales.stream()
                .collect(Collectors.groupingBy(Sale::getProduct, Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("Aucune vente enregistrée");
    }

    @Override
    public List<Sale> getSalesAbove(double threshold) throws RemoteException {
        return sales.stream()
                .filter(s -> s.getAmount() > threshold)
                .collect(Collectors.toList());
    }

    @Override
    public List<Sale> getAllSales() throws RemoteException {
        return new ArrayList<>(sales);
    }
}