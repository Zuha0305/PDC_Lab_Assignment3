# Parallel and Distributed Computing Lab
## Assignment No. 03 — Fall 2026

<p align="center">

**Air University, Kharian Campus**  
**Department of Computer Science**  
**Faculty of Computing & Artificial Intelligence**

</p>

---

## Assignment Information

| Detail | Information |
|---|---|
| University | Air University, Kharian Campus |
| Department | Department of Computer Science |
| Subject | Parallel and Distributed Computing Lab |
| Course Code | CS-426L |
| Semester | Fall 2026 |
| Assignment Number | 03 |
| Total Marks | 10 |
| Faculty Member | Mr. Qaiser Ali |
| Student Registration No. | 247122 |
| CLO | CLO-2 |
| GA | GA-5 |
| Bloom's Taxonomy Level | C3 |

## GitHub Repository

**Repository Link:** [Add Your GitHub Repository URL Here]

This repository contains the implementation, configuration files, documentation, and screenshot evidence for all four questions of Assignment No. 03.

The assignment has been organized question-wise to maintain clarity, readability, and easy navigation.

> **Version Control Requirement:** The assignment requires 100+ meaningful and readable Git commits. Each commit should represent a logical development step rather than an unexplained or repetitive change.

---

# Table of Contents

- [Project Overview](#project-overview)
- [Tools and Technologies](#tools-and-technologies)
- [Q1 — IDE Setup and Debugger Integration](#q1--ide-setup-and-debugger-integration)
- [Q2 — Cluster Execution and Device Drivers](#q2--cluster-execution-and-device-drivers)
- [Q3 — MPI Ping-Pong Communication](#q3--mpi-ping-pong-communication)
- [Q4 — MPI Scatter and Gather](#q4--mpi-scatter-and-gather)
- [Repository Structure](#repository-structure)
- [Screenshot Evidence](#screenshot-evidence)
- [Git and Version Control](#git-and-version-control)
- [Learning Outcomes](#learning-outcomes)

---

# Project Overview

This assignment explores the practical concepts of **Parallel and Distributed Computing (PDC)** through the MPJ Express message-passing environment.

The main objective is to understand how parallel Java applications are configured, executed, debugged, and managed across multiple processes.

The assignment is divided into four major tasks:

| Question | Topic | Marks |
|---|---|---:|
| Q1 | IDE Setup, Debugger Plugin Integration, and Multicore/Remote Debugging | 2 |
| Q2 | Cluster Execution, Device Drivers, Native Compilation, and Daemon Administration | 2 |
| Q3 | MPI Environment Lifecycle, Communicators, and Ping-Pong Messaging | 4 |
| Q4 | Collective Communication using Scatter and Gather | 2 |
| **Total** | | **10** |

The practical work uses MPJ Express to demonstrate communication between processes and the distribution and aggregation of data.

# Tools and Technologies

The following tools and technologies are relevant to the assignment:

| Tool / Technology | Purpose |
|---|---|
| Java Development Kit (JDK 21) | Java development and compilation |
| MPJ Express 0.44 | MPI-based parallel Java execution |
| Eclipse IDE | Java project development and debugging |
| MPJ Express Debugger | Debugging parallel Java applications |
| Visual Studio Community | Native DLL project configuration |
| Microsoft MPI SDK | Native MPI development support |
| Visual Studio Code | Source code editing and repository management |
| Git | Version control |
| GitHub | Remote repository hosting |
| Windows | Development environment |

---

# Q1 — IDE Setup and Debugger Integration

**Marks: 2 | CLO-2 | GA-5 | BT Level: C3**

## Objective

To configure the Eclipse IDE for MPJ Express development, integrate the MPJ Express Debugger plugin, and understand local multicore and remote debugging workflows.

## 1. System Prerequisites

The setup requires:

- Windows operating system.
- Java Development Kit (JDK).
- Eclipse IDE for Java Developers.
- MPJ Express installation.
- MPJ Express Debugger package.
- Access to the MPJ Express library directory.

## 2. MPJ Express Debugger Installation

The debugger integration involves the following steps:

1. Download and extract the MPJ Express Debugger package.
2. Locate the debugger JAR file.
3. Copy the JAR file into the Eclipse plugins directory.
4. Launch Eclipse with Administrator privileges.
5. Open the Run Configurations menu.
6. Verify that the **MPJ Express Application** option is available.

## 3. Java Project Configuration

A new Java project is created in Eclipse.

The MPJ Express library is added as an external JAR:

`C:\MPJ\lib\mpj.jar`

This allows the Java application to access MPI classes and communication routines.

## 4. Multicore Run Configuration

The MPJ Express Application configuration is used to execute the application.

The configuration includes:

- MPJ Express installation path.
- Main Java class.
- Number of processes.
- Multicore device selection.
- Required execution parameters.

The multicore device enables multiple MPI processes to execute on the same computer.

## 5. Local Debugging Workflow

The local debugging workflow includes:

1. Create an MPJ Express run configuration.
2. Open the MPJ Parameters tab.
3. Add the debug port parameter, such as `8000`.
4. Place breakpoints in the Java source code.
5. Launch the application in Debug mode.
6. Switch to the Debug Perspective.
7. Inspect individual process threads.
8. Use Step Into, Step Over, and Step Return to examine program execution.

## 6. Remote Debugging

Remote debugging allows parallel applications to be examined beyond a single local process environment.

| Multicore Debugging | Distributed Cluster Debugging |
|---|---|
| Processes execute on one computer. | Processes execute across networked computers. |
| Uses local process execution. | Requires cluster configuration. |
| Uses host socket ports for debugging. | Uses machine configuration and remote execution setup. |
| Suitable for local parallel testing. | Suitable for distributed execution environments. |

A working directory state partition error during cluster execution may require checking the working directory configuration and ensuring that the required application files are accessible to the participating nodes.

## Q1 Outcome

This task demonstrates the configuration of an MPJ Express development environment and explains how parallel applications can be executed and debugged in multicore and distributed environments.

**Evidence:** Refer to `Q1_IDE_Setup_Debugging/screenshots/`.

---

# Q2 — Cluster Execution and Device Drivers

**Marks: 2 | CLO-2 | GA-5 | BT Level: C3**

## Objective

To understand MPJ Express communication devices, native MPI integration, cluster configuration, and daemon administration.

## 1. MPJ Express Communication Devices

MPJ Express supports different communication devices for parallel execution.

| Device | Description |
|---|---|
| `niodev` | Uses Java New I/O (NIO) for communication between processes. |
| `hybdev` | Hybrid communication device combining Java-based and native communication mechanisms. |
| `native` | Uses a native MPI implementation through a JNI-based interface. |

These devices provide different approaches to communication depending on the execution environment and available native MPI support.

## 2. Native MPI Compilation

The native MPJ Express device requires a JNI wrapper library named:

`nativempjdev.dll`

The native compilation workflow involves:

1. Creating an Empty DLL project in Visual Studio.
2. Configuring Java include directories.
3. Configuring MPI include directories.
4. Linking the native MPI library.
5. Adding the native Java source and corresponding header files.
6. Building the project.
7. Deploying the generated DLL into the MPJ Express library directory.

The native configuration requires compatible Java, MPI, compiler, and system architectures.

## 3. Cluster Configuration

A cluster configuration file defines the machines participating in distributed execution.

The configuration identifies the host machines and their relevant execution details.

A typical configuration structure contains:

- Hostname or machine address.
- Number of available processes or slots.
- Machine-specific execution information.

The exact configuration format must follow the MPJ Express version being used.

## 4. Daemon Administration

MPJ Express uses daemons to manage distributed process execution across cluster nodes.

The administrative operations include:

| Operation | Purpose |
|---|---|
| Boot | Starts the MPJ Express daemon. |
| Status | Checks daemon status. |
| Clean | Cleans up processes or execution resources. |
| Halt | Stops the daemon. |

### Windows Daemon Commands

The following commands are used with the MPJ Express installation:

```bat
C:\MPJ\bin\mpjdaemon.bat -boot
```

```bat
C:\MPJ\bin\mpjdaemon.bat -status
```

```bat
C:\MPJ\bin\mpjdaemon.bat -halt
```

The clean operation should be performed using the cleanup mechanism supported by the installed MPJ Express version.

## 5. JVM Memory Parameters

JVM memory parameters can be passed during application execution to control memory allocation.

Examples:

```text
-Xms256m
-Xmx1024m
```

- `-Xms` specifies the initial heap size.
- `-Xmx` specifies the maximum heap size.

These parameters are useful when running applications that require more memory.

## 6. Command-Line Arguments and Logging

Application arguments can be accessed after MPI initialization through the Java `args` array.

Example:

```java
MPI.Init(args);

for (String arg : args) {
    System.out.println(arg);
}
```

Logging helps monitor application execution and troubleshoot problems.

Log levels can be configured according to the supported logging configuration of the installed MPJ Express version and its execution scripts, core libraries, and daemon components.

## Q2 Outcome

This task explains the communication mechanisms of MPJ Express, the requirements of native MPI integration, cluster configuration, and daemon management.

**Evidence:** Refer to `Q2_Cluster_Execution/`.

---

# Q3 — MPI Ping-Pong Communication

**Marks: 4 | CLO-2 | GA-5 | BT Level: C3**

## Objective

To implement point-to-point communication between two MPI processes using MPJ Express and understand the MPI application lifecycle.

## 1. MPI Application Lifecycle

An MPI application follows three main stages:

<pre>
Initialization
     |
     v
Communication and Computation
     |
     v
Finalization
</pre>

### Initialization

The MPI environment is initialized using:

```java
MPI.Init(args);
```

### Communication and Computation

Processes communicate through message-passing routines such as `Send()` and `Recv()`.

### Finalization

The MPI environment is terminated using:

```java
MPI.Finalize();
```

## 2. Core MPI Routines

| MPI Routine | Purpose |
|---|---|
| `MPI_INIT` | Initializes the MPI execution environment. |
| `MPI_COMM_SIZE` | Returns the number of processes in a communicator. |
| `MPI_COMM_RANK` | Identifies the rank of the current process. |
| `MPI_SEND` | Sends data from one process to another. |
| `MPI_RECV` | Receives data from another process. |
| `MPI_FINALIZE` | Terminates the MPI environment. |

In MPJ Express Java, these routines are accessed through the `MPI` class and communicator methods.

## 3. MPI Communicators

Communicators define groups of processes that can communicate with each other.

| Communicator | Description |
|---|---|
| `MPI_COMM_WORLD` | Includes all processes participating in the MPI application. |
| `MPI_COMM_SELF` | Represents only the calling process. |
| `MPI_COMM_NULL` | Represents a null or invalid communicator. |

## 4. Point-to-Point and Collective Communication

**Point-to-point communication** transfers messages between individual processes. Examples include `Send()` and `Recv()`.

**Collective communication** involves a group of processes participating in a coordinated operation, such as Scatter and Gather.

## 5. Ping-Pong Program

### Program Description

The Ping-Pong application demonstrates continuous communication between two processes.

- Process 0 initializes an integer counter to zero.
- Process 0 sends the counter to Process 1.
- Process 1 receives the counter.
- Process 1 increments the counter by one.
- Process 1 sends the updated value back to Process 0.
- The exchange continues until the counter reaches 10.
- Both processes finalize the MPI environment.

### Communication Flow

<pre>
          Process 0
              |
       Initialize counter = 0
              |
              v
        Send counter to P1
              |
              v
          Process 1
              |
        Receive counter
              |
        Increment counter
              |
        Send counter to P0
              |
              v
          Process 0
              |
       Receive updated value
              |
       Is counter >= 10?
          /       \
        No         Yes
        |           |
     Repeat       Finalize
</pre>

### Source Code

File: `Q3_MPI_Ping_Pong/PingPong.java`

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

## 6. Compilation and Execution

Open the terminal inside the Q3 directory.

Compile:

```powershell
javac -cp "C:\MPJ\lib\mpj.jar" PingPong.java
```

Execute using two processes:

```powershell
C:\MPJ\bin\mpjrun.bat -np 2 -dev multicore -cp ".;C:\MPJ\lib\mpj.jar" PingPong
```

### Expected Result

The output should show the counter being exchanged between Process 0 and Process 1.

The counter starts at `0` and reaches `10`, after which both processes terminate.

## Q3 Outcome

The Ping-Pong implementation demonstrates MPI initialization, process identification, point-to-point message passing, synchronized communication, and clean termination.

**Source File:** `Q3_MPI_Ping_Pong/PingPong.java`

**Evidence:** Refer to `Q3_MPI_Ping_Pong/screenshots/`.

---

# Q4 — MPI Scatter and Gather

**Marks: 2 | CLO-2 | GA-5 | BT Level: C3**

## Objective

To implement collective communication using Scatter and Gather operations in a four-process Java application.

## 1. Collective Communication

Collective communication involves coordinated communication among all processes in a communicator.

Two important collective operations are:

### Scatter

Scatter distributes portions of an array from a root process to all processes in a communicator.

### Gather

Gather collects data from all processes and combines their individual contributions into a destination buffer at the root process.

## 2. Scatter and Gather Comparison

| Scatter | Gather |
|---|---|
| Distributes data from the root. | Collects data at the root. |
| Divides the original array into segments. | Combines individual process buffers. |
| Sends data to all participating ranks. | Receives data from all participating ranks. |
| Used for parallel data distribution. | Used for result aggregation. |

## 3. Nine Parameters

Both Scatter and Gather use nine parameters.

| Parameter | Description |
|---|---|
| `sendbuf` | Source buffer containing the data to send. |
| `sendoffset` | Starting position in the source buffer. |
| `sendcount` | Number of elements sent per process. |
| `sendtype` | Datatype of the sent elements. |
| `recvbuf` | Destination buffer for received data. |
| `recvoffset` | Starting position in the destination buffer. |
| `recvcount` | Number of elements received per process. |
| `recvtype` | Datatype of received elements. |
| `root` | Rank of the process coordinating the operation. |

## 4. Program Scenario

The program uses four processes and an array of sixteen integers.

**Initial Array:**

```text
1 2 3 4 5 6 7 8 9 10 11 12 13 14 15 16
```

The unit size is four, so each process receives four elements.

| Process | Received Elements | After Doubling |
|---|---|---|
| Process 0 | 1 2 3 4 | 2 4 6 8 |
| Process 1 | 5 6 7 8 | 10 12 14 16 |
| Process 2 | 9 10 11 12 | 18 20 22 24 |
| Process 3 | 13 14 15 16 | 26 28 30 32 |

## 5. Program Workflow

1. Initialize the MPI environment.
2. Identify each process rank and total process count.
3. Verify that exactly four processes are running.
4. Set the unit size to four.
5. Process 0 initializes an array containing sixteen integers.
6. Scatter distributes four elements to each process.
7. Every process doubles its received values locally.
8. Gather collects the modified arrays at Process 0.
9. Process 0 displays the final gathered array.
10. All processes finalize the MPI environment.

### Communication Flow

<pre>
             Process 0
          Original Array
     1 2 3 4 ... 13 14 15 16
                 |
               Scatter
                 |
      +----------+----------+
      |          |          |
   Process 0  Process 1  Process 2  Process 3
    1-4        5-8        9-12      13-16
      |          |          |          |
    Double     Double     Double     Double
      |          |          |          |
      +----------+----------+----------+
                 |
               Gather
                 |
             Process 0
                 |
          Final Gathered Array
  2 4 6 8 10 12 14 16 18 20 22 24 26 28 30 32
</pre>

### Source Code

File: `Q4_MPI_Scatter_Gather/ScatterGather.java`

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
```

## 6. Compilation and Execution

Open the terminal inside the Q4 directory.

Compile:

```powershell
javac -cp "C:\MPJ\lib\mpj.jar" ScatterGather.java
```

Execute using four processes:

```powershell
C:\MPJ\bin\mpjrun.bat -np 4 -dev multicore -cp ".;C:\MPJ\lib\mpj.jar" ScatterGather
```

### Expected Final Output

```text
Final Gathered Array:

2 4 6 8 10 12 14 16 18 20 22 24 26 28 30 32
```

The order of process-specific console messages may vary because multiple processes execute concurrently. The gathered array at the root should preserve the rank-wise order of the received segments.

## Q4 Outcome

This task demonstrates collective communication through data distribution, local parallel computation, and result aggregation.

**Source File:** `Q4_MPI_Scatter_Gather/ScatterGather.java`

**Evidence:** Refer to `Q4_MPI_Scatter_Gather/screenshots/`.

---

# Repository Structure

The repository is organized into separate directories for each question.

```text
PDC_Lab_Assignment3/
│
├── README.md
│
├── Q1_IDE_Setup_Debugging/
│   ├── README.md
│   └── screenshots/
│
├── Q2_Cluster_Execution/
│   ├── README.md
│   ├── machines.conf
│   ├── scripts/
│   │   ├── start_daemon.bat
│   │   ├── check_daemon.bat
│   │   └── stop_daemon.bat
│   └── MPJNative/
│
├── Q3_MPI_Ping_Pong/
│   ├── PingPong.java
│   ├── README.md
│   └── screenshots/
│
├── Q4_MPI_Scatter_Gather/
│   ├── ScatterGather.java
│   ├── README.md
│   └── screenshots/
│
└── Assignment_Report/
```

---

# Screenshot Evidence

Screenshots are included to document the implementation process, configuration, compilation, execution, and observed results.

Each screenshot should have a short explanation describing what it demonstrates.

## Q1 — IDE Setup and Debugger Integration

| Screenshot | Description |
|---|---|
| Eclipse IDE setup | Shows the configured Eclipse development environment. |
| Debugger plugin | Shows the MPJ Express debugger integration. |
| Run Configurations | Shows the MPJ Express Application option. |
| Project library setup | Shows the external `mpj.jar` library. |
| Debugging workflow | Shows breakpoints and the Debug Perspective, if successfully tested. |

## Q2 — Cluster Execution

| Screenshot | Description |
|---|---|
| Daemon boot | Shows the MPJ Express daemon startup. |
| Daemon status | Shows the daemon status check. |
| Daemon halt | Shows the daemon shutdown operation. |
| Native project configuration | Shows the Visual Studio native DLL project setup. |

## Q3 — Ping-Pong Communication

| Screenshot | Description |
|---|---|
| Source code | Shows the PingPong.java implementation. |
| Compilation | Shows successful Java compilation. |
| Execution | Shows communication between Process 0 and Process 1. |

## Q4 — Scatter and Gather

| Screenshot | Description |
|---|---|
| Source code | Shows the ScatterGather.java implementation. |
| Compilation | Shows successful compilation. |
| Scatter execution | Shows data distribution among four processes. |
| Gather execution | Shows the final aggregated array at Process 0. |

> Every screenshot should be stored in the relevant question's `screenshots` directory. Use descriptive filenames and include a 1–2 line explanation in the corresponding question README.

---

# Git and Version Control

GitHub is used to maintain the assignment's development history and document its progress.

The assignment requires **100+ readable and meaningful commits**.

A good commit history should reflect individual development stages, such as:

- Creating the project structure.
- Adding configuration files.
- Integrating required libraries.
- Implementing MPI initialization.
- Adding process identification.
- Implementing message passing.
- Adding Scatter and Gather operations.
- Improving documentation.
- Adding screenshot evidence.
- Updating the final assignment report.

### Common Git Commands

Check repository status:

```bash
git status
```

Stage changes:

```bash
git add -A
```

Commit changes:

```bash
git commit -m "Add meaningful description of changes"
```

Push commits to GitHub:

```bash
git push origin main
```

Review commit history:

```bash
git log --oneline
```

**Commit quality matters:** Each message should clearly explain what was added, modified, or improved. Avoid meaningless messages such as `update`, `changes`, or `final`.

---

# Learning Outcomes

After completing this assignment, the following concepts are covered:

1. Configuring an IDE for MPJ Express application development.
2. Integrating debugger support and understanding multicore and remote debugging.
3. Understanding MPJ Express communication devices and cluster execution.
4. Managing MPJ Express daemons through administrative commands.
5. Understanding the MPI initialization, communication, and finalization lifecycle.
6. Identifying processes using ranks and communicators.
7. Implementing point-to-point communication using Send and Recv.
8. Implementing collective communication using Scatter and Gather.
9. Distributing data among multiple processes and aggregating parallel results.
10. Maintaining project history and documentation using Git and GitHub.

---

# Conclusion

Assignment No. 03 provides practical exposure to the fundamental concepts of Parallel and Distributed Computing using MPJ Express.

Through IDE configuration, debugger integration, cluster administration, and MPI programming, the assignment demonstrates how parallel applications are developed and managed.

The Ping-Pong application illustrates communication between two processes, while the Scatter and Gather implementation demonstrates how data can be distributed among multiple processes, processed independently, and collected at a central process.

Together, these tasks build an understanding of parallel execution, message passing, collective communication, and distributed application development.

---

<p align="center">

**Parallel and Distributed Computing Lab — CS-426L**  
**Air University, Kharian Campus**  
**Assignment No. 03 | Fall 2026**

</p>