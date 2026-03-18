package ExerciceFibo;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class FibonacciImp extends UnicastRemoteObject implements Ifibonacci {

    protected FibonacciImp() throws RemoteException {
        super();
    }

    @Override
    public long calculerFibo(int n) throws RemoteException {
        System.out.println("Calculer de Fibonacci pour n = " + n);
        
        if (n <= 1) return n;
        long a = 0, b = 1;
        for (int i = 2; i <= n; i++) {
            long t = a + b;
            a = b;
            b = t;
        }
        return b;
    }
}