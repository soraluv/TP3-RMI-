package ExerciceBanque;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.List;

public class RemoteBank extends UnicastRemoteObject implements RemoteBanque {
    private List<Compte> cs;

    public RemoteBank() throws RemoteException {
        super(); 
        cs = new ArrayList<Compte>();
        
        cs.add(new Compte(5000, "Ahmed"));
        cs.add(new Compte(3000, "Sara"));
    }
     public void remplirComptes(List<Compte> nvComptes) {
        this.cs.addAll(nvComptes);
    }

    @Override
    public int getSolde(int i) throws RemoteException {
            return cs.get(i).getSolde();
        
        
    }

    @Override
    public String getProprietaire(int i) throws RemoteException {
            return cs.get(i).getProprietaire();
    }
}