import mpi.MPI;

public class ScatterGather {
    public static void main(String[] args) {

        MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();
    }
}