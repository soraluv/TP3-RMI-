package ExerciceFibo;
import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Ifibonacci extends Remote {
    public long calculerFibo(int n) throws RemoteException;
}