# Q3 — MPI Ping-Pong Communication

## 1. Introduction

The purpose of this task is to implement point-to-point communication between two MPI processes using MPJ Express.

The program follows a ping-pong communication pattern in which Process 0 sends a counter to Process 1. Process 1 increments the counter and sends it back.

The communication continues until the counter reaches 10.

## 2. Software Requirements

- Java Development Kit (JDK)
- MPJ Express 0.44
- Java-compatible IDE or text editor

## 3. Source Code

File: `PingPong.java`

```java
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
```

## 4. Program Explanation

### MPI Initialization

```java
MPI.Init(args);
```

Initializes the MPI execution environment.

### Process Identification

```java
int rank = MPI.COMM_WORLD.Rank();
```

Returns the rank of the current process.

### Sending Data

```java
MPI.COMM_WORLD.Send(
    counter, 0, 1, MPI.INT, 1, tag
);
```

Sends the counter from Process 0 to Process 1.

### Receiving Data

```java
MPI.COMM_WORLD.Recv(
    counter, 0, 1, MPI.INT, 1, tag
);
```

Receives the updated counter.

### Counter Increment

Process 1 increments the received value by one before sending it back.

## 5. Execution

Navigate to the Q3 directory:

```powershell
cd "C:\Users\zuhai\OneDrive\Documents\PDC_Lab\PDC_Lab_Assignment3\Q3_MPI_Ping_Pong"
```

Compile:

```powershell
javac -cp "C:\MPJ\lib\mpj.jar" PingPong.java
```

Execute using two processes:

```powershell
C:\MPJ\bin\mpjrun.bat -np 2 -dev multicore -cp ".;C:\MPJ\lib\mpj.jar" PingPong
```

## 6. Expected Output

The output should demonstrate:

1. Process 0 initializes the counter to 0.
2. Process 0 sends the counter to Process 1.
3. Process 1 receives and increments it.
4. Process 1 sends the updated value back.
5. Process 0 receives the updated value.
6. The communication repeats until the counter reaches 10.

The final counter value should be 10.

Intermediate messages from the two processes may appear in different orders.

## 7. Applications

Point-to-point MPI communication is useful in:

- Distributed computing
- Parallel algorithms
- Inter-process communication
- Scientific simulations
- Message-passing applications

## 8. Conclusion

The Ping-Pong program demonstrates point-to-point communication using MPI Send and Receive operations. It explains how two processes exchange data and coordinate their execution through message passing.