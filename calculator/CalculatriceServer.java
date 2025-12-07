package calculator;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class CalculatriceServer {
    public static void main(String[] args) throws RemoteException {
        try {
            // Create the RMI registry on port 1099
            Registry registry = LocateRegistry.createRegistry(1099);
            
            // Create a Calculatrice object
            Calculatrice calc = new Calculatrice();
            
            // Bind it to the registry
            registry.rebind("Calculatrice", calc);
            
            System.out.println("Calculatrice server is ready");
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
