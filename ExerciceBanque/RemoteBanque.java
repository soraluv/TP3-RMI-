package ExerciceBanque;
import java.rmi.Remote;
import java.rmi.RemoteException;

public interface RemoteBanque extends Remote {
    
    public int getSolde(int i) throws RemoteException;
    
    public String getProprietaire(int i) throws RemoteException;
}
