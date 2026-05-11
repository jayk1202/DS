import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class RingAlgorithm {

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

       
        System.out.print(
                "\nEnter process initiating election: ");

        int initiator =
                sc.nextInt() - 1;

        if(!active[initiator]) {

            System.out.println(
                    "Initiator process is failed.");

            return;
        }

        List<Integer> ring =
                new ArrayList<>();

        int i = initiator;

        System.out.println(
                "\nElection Ring:");

        do {

            if(active[i]) {

                System.out.print(
                        process[i] + " -> ");

                ring.add(process[i]);
            }

            i = (i + 1) % n;

        } while(i != initiator);

        int leader =
                Collections.max(ring);

        System.out.println(
                "\n\nLeader elected (Ring): Process "
                        + leader);
        sc.close();
    }
}