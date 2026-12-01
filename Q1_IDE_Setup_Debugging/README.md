# Q1 — IDE Setup and Debugging Using MPJ Express

## 1. Introduction

This task focuses on setting up the MPJ Express environment in Eclipse IDE and understanding how to execute and debug MPI programs in Java.

The objective is to configure the required libraries, create an MPI-based Java application, and explore debugging features.

## 2. Software Requirements

- Java Development Kit (JDK 21)
- Eclipse IDE for Java Developers
- MPJ Express 0.44
- MPJ Express Debugger Plugin

## 3. Environment Configuration

MPJ Express was installed in:

```text
C:\MPJ
```

The Java installation was configured using the JAVA_HOME environment variable.

The MPJ Express library was added to the Eclipse project's Java Build Path.

Library location:

```text
C:\MPJ\lib\mpj.jar
```

## 4. MPI Debugging Demonstration

The following Java program demonstrates basic MPI initialization and process information.

```java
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
```

### Explanation

- `MPI.Init(args)` initializes the MPI environment.
- `Rank()` identifies the current process.
- `Size()` returns the total number of processes.
- `rank * 10` demonstrates process-specific calculations.
- `MPI.Finalize()` terminates the MPI environment.

## 5. Multicore Execution

MPJ Express supports multicore execution, allowing multiple MPI processes to execute on the same computer.

Example execution command:

```powershell
C:\MPJ\bin\mpjrun.bat -np 2 -dev multicore -cp "C:\path\to\bin;C:\MPJ\lib\mpj.jar" q1debug.DebugDemo
```

Here:

- `-np 2` specifies two processes.
- `-dev multicore` selects the multicore device.
- `-cp` specifies the Java classpath.

Actual execution results should be added after successful testing.

## 6. Debugging Features

The Eclipse debugging environment provides the following features:

- Breakpoints: Pause execution at a selected line.
- Step Into (F5): Enter a method.
- Step Over (F6): Execute the current line without entering a method.
- Step Return (F7): Complete the current method and return to its caller.
- Resume (F8): Continue program execution.

These features help identify logical errors and inspect program execution.

## 7. Multicore vs Remote Debugging

| Multicore Debugging | Remote Debugging |
| --- | --- |
| Processes execute on one computer. | Processes may execute on remote machines. |
| Easier to configure. | Requires additional network configuration. |
| Useful for local testing. | Useful for distributed applications. |

## 8. Industry Applications

MPI debugging is useful in:

- Scientific computing
- Weather forecasting
- Parallel simulations
- High-performance computing
- Distributed data processing

## 9. Conclusion

This task introduces the configuration of MPJ Express with Eclipse and the fundamentals of debugging MPI-based Java applications. It provides an understanding of process identification, multicore execution, and debugging tools.

**Note:** Record successful execution and debugging results only after verifying them.