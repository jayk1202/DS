import java.util.*;

public class  BullyAlgorithm{

    static int n;
    static int[] process;
    static boolean[] active;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print(
                "Enter number of processes: ");

        n = sc.nextInt();

        process = new int[n];

        active = new boolean[n];

        // Assign Process IDs
        for(int i=0;i<n;i++) {

            process[i] = i + 1;

            active[i] = true;
        }

        System.out.println(
                "\nProcesses are:");

        for(int i=0;i<n;i++) {

            System.out.print(
                    process[i] + " ");
        }

        // Fail process
        System.out.print(
                "\n\nEnter process to fail: ");

        int fail = sc.nextInt();

        active[fail - 1] = false;

        System.out.println(
                "Process " + fail +
                        " failed.");

        
              

    // Bully Algorithm


        System.out.print(
                "\nEnter process initiating election: ");

        int initiator =
                sc.nextInt() - 1;

        if(!active[initiator]) {

            System.out.println(
                    "Initiator process is failed.");

            return;
        }

        System.out.println(
                "\nElection messages:");

        for(int i=initiator+1;i<n;i++) {

            if(active[i]) {

                System.out.println(
                        "Process " +
                                process[initiator] +
                                " -> Process " +
                                process[i]);
            }
        }

        int leader = -1;

        for(int i=n-1;i>=0;i--) {

            if(active[i]) {

                leader = process[i];

                break;
            }
        }

        System.out.println(
                "\nLeader elected (Bully): Process "
                        + leader);
        sc.close();
    }

    }