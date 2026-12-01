# Q4 — MPI Scatter and Gather Operations

## 1. Introduction

The objective of this task is to demonstrate collective communication using MPJ Express.

An array containing 16 integers is initialized by Process 0. The array is distributed among four MPI processes using the Scatter operation.

Each process doubles its assigned values. The Gather operation then collects the processed values at Process 0.

## 2. Software Requirements

- Java Development Kit (JDK)
- MPJ Express 0.44
- Java-compatible IDE or text editor

## 3. Source Code

File: `ScatterGather.java`

```java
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

        // Scatter operation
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

        // Each process doubles its assigned values
        for (int i = 0; i < unitSize; i++) {
            receiveBuffer[i] *= 2;
        }

        System.out.println("Process " + rank + " doubled:");

        for (int value : receiveBuffer) {
            System.out.print(value + " ");
        }

        System.out.println();

        // Gather operation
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
```

## 4. Program Explanation

### Array Initialization

Process 0 initializes an array containing integers from 1 to 16.

### Scatter Operation

```java
MPI.COMM_WORLD.Scatter(
    sendBuffer, 0, unitSize, MPI.INT,
    receiveBuffer, 0, unitSize, MPI.INT,
    0
);
```

The Scatter operation distributes four elements to each of the four processes.

### Local Processing

Each process doubles its assigned elements.

For example:

- Process 0 receives 1, 2, 3, 4 and produces 2, 4, 6, 8.
- Process 1 receives 5, 6, 7, 8 and produces 10, 12, 14, 16.
- Process 2 receives 9, 10, 11, 12 and produces 18, 20, 22, 24.
- Process 3 receives 13, 14, 15, 16 and produces 26, 28, 30, 32.

### Gather Operation

```java
MPI.COMM_WORLD.Gather(
    receiveBuffer, 0, unitSize, MPI.INT,
    gatherBuffer, 0, unitSize, MPI.INT,
    0
);
```

The Gather operation collects the processed data from all four processes at Process 0.

## 5. Execution

Navigate to the Q4 directory:

```powershell
cd "C:\Users\zuhai\OneDrive\Documents\PDC_Lab\PDC_Lab_Assignment3\Q4_MPI_Scatter_Gather"
```

Compile:

```powershell
javac -cp "C:\MPJ\lib\mpj.jar" ScatterGather.java
```

Execute using four processes:

```powershell
C:\MPJ\bin\mpjrun.bat -np 4 -dev multicore -cp ".;C:\MPJ\lib\mpj.jar" ScatterGather
```

## 6. Expected Output

Original array:

```text
1 2 3 4 5 6 7 8 9 10 11 12 13 14 15 16
```

Final gathered array:

```text
2 4 6 8 10 12 14 16 18 20 22 24 26 28 30 32
```

The order of intermediate process messages may vary because MPI processes execute concurrently.



## 7. Applications

Scatter and Gather operations are useful in:

- Parallel data processing
- Matrix computations
- Scientific computing
- Distributed simulations
- Large-scale numerical applications

## 8. Conclusion

This task demonstrates collective communication using MPI Scatter and Gather operations. It explains how data can be distributed among multiple processes, processed independently, and collected back into a single result.