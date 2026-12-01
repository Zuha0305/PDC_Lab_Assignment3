import mpi.MPI;

public class ScatterGather {

    public static void main(String[] args) {

        MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();

        if (size != 4) {
            if (rank == 0) {
                System.out.println(
                    "Error: This program requires 4 processes."
                );
            }

            MPI.Finalize();
            return;
        }

        int unitSize = 4;

        int[] sendBuffer = new int[16];
        int[] receiveBuffer = new int[unitSize];
        int[] gatherBuffer = new int[16];

        // Process 0 initializes the original array
        if (rank == 0) {

            for (int i = 0; i < 16; i++) {
                sendBuffer[i] = i + 1;
            }

            System.out.println("Original Array:");

            for (int value : sendBuffer) {
                System.out.print(value + " ");
            }

            System.out.println();
        }

        // Scatter: Distribute 4 elements to each process
        MPI.COMM_WORLD.Scatter(
            sendBuffer, 0, unitSize, MPI.INT,
            receiveBuffer, 0, unitSize, MPI.INT,
            0
        );

        System.out.println("Process " + rank + " received:");

        for (int value : receiveBuffer) {
            System.out.print(value + " ");
        }

        System.out.println();

        // Each process doubles its received values
        for (int i = 0; i < unitSize; i++) {
            receiveBuffer[i] *= 2;
        }

        System.out.println("Process " + rank + " doubled:");

        for (int value : receiveBuffer) {
            System.out.print(value + " ");
        }

        System.out.println();

        // Gather: Collect processed arrays at Process 0
        MPI.COMM_WORLD.Gather(
            receiveBuffer, 0, unitSize, MPI.INT,
            gatherBuffer, 0, unitSize, MPI.INT,
            0
        );

        if (rank == 0) {

            System.out.println("\nFinal Gathered Array:");

            for (int value : gatherBuffer) {
                System.out.print(value + " ");
            }

            System.out.println();
        }

        MPI.Finalize();
    }
}