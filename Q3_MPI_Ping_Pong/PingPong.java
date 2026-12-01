import mpi.MPI;

public class PingPong {
    public static void main(String[] args) {

        MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();

        if (size != 2) {
            if (rank == 0) {
                System.out.println(
                    "Error: This program requires exactly 2 processes."
                );
            }

            MPI.Finalize();
            return;
        }

        int tag = 100;
        int[] counter = new int[1];

        if (rank == 0) {
            counter[0] = 0;

            System.out.println("Process 0 initialized counter.");

            while (counter[0] < 10) {
            }
        }
    }
}