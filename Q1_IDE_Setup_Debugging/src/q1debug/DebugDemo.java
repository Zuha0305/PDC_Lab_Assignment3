package q1debug;
import mpi.MPI;

public class DebugDemo {

    public static void main(String[] args) {

        MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();

        System.out.println("Debugging MPJ Express");
        System.out.println("Process Rank: " + rank);
        System.out.println("Total Processes: " + size);

        int result = rank * 10;

        System.out.println("Calculated Result: " + result);

        MPI.Finalize();
    }
}
