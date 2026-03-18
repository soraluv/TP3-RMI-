package ExerciceFibo;
import java.rmi.Naming;
import java.util.Scanner;

public class FiboClient {
    public static void main(String[] args) {
        try {
            Ifibonacci sb = (Ifibonacci) Naming.lookup("rmi://localhost/FiboService");
            Scanner s = new Scanner(System.in);
            System.out.print("Entrez un nombre pour calculer fibonacci : ");
            int n =s.nextInt();
            long resultat = sb.calculerFibo(n);
            System.out.println("Le resultat de Fibonacci(" + n + ")  " + resultat);
            s.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}