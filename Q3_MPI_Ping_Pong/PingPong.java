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

                MPI.COMM_WORLD.Send(
                    counter, 0, 1, MPI.INT, 1, tag
                );

                System.out.println(
                    "Process 0 sent: " + counter[0]
                );

                MPI.COMM_WORLD.Recv(
                    counter, 0, 1, MPI.INT, 1, tag
                );

                System.out.println(
                    "Process 0 received: " + counter[0]
                );
            }

        } else if (rank == 1) {

            while (true) {

                MPI.COMM_WORLD.Recv(
                    counter, 0, 1, MPI.INT, 0, tag
                );

                System.out.println(
                    "Process 1 received: " + counter[0]
                );

                counter[0]++;

                System.out.println(
                    "Process 1 incremented: " + counter[0]
                );

                MPI.COMM_WORLD.Send(
                    counter, 0, 1, MPI.INT, 0, tag
                );

                System.out.println(
                    "Process 1 sent: " + counter[0]
                );

                if (counter[0] >= 10) {
                    break;
                }
            }
        }

        MPI.Finalize();
    }
}