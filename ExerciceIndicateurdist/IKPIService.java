package ExerciceIndicateurdist;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
import java.util.Map;

public interface IKPIService extends Remote {
    void addSale(Sale sale) throws RemoteException;
    double getTotalRevenue() throws RemoteException;
    Map<String, Double> getRevenueByRegion() throws RemoteException;
    String getMostSoldProduct() throws RemoteException;
    List<Sale> getSalesAbove(double threshold) throws RemoteException;
    List<Sale> getAllSales() throws RemoteException;
}