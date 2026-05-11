import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ArithmeticServer {

    public static void main(String[] args) {

        try {

            Registry registry =
                    LocateRegistry.createRegistry(2117);

            ArithmeticServiceImpl arithmeticService =
                    new ArithmeticServiceImpl();

            Naming.rebind(
                    "rmi://localhost:2117/ArithmeticService",
                    arithmeticService);

            System.out.println(
                    "Arithmetic Server is ready...");

        }

        catch(Exception e) {

            e.printStackTrace();
        }
    }
}