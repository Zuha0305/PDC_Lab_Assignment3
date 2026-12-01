# Q2 — Cluster Execution, Device Drivers and Native Compilation

## 1. Introduction

This task explores cluster execution using MPJ Express, its communication devices, daemon administration, native compilation requirements, JVM configuration, Java arguments, and logging.

## 2. Cluster Configuration

A cluster configuration file named `machines.conf` is used to specify the machines participating in parallel execution.

Example local configuration:

```text
localhost
```

This configuration represents a local machine for testing purposes.

For an actual distributed cluster, the configuration must contain the appropriate machine hostnames or addresses.

## 3. MPJ Express Device Drivers

MPJ Express provides different communication devices.

| Device | Description |
| --- | --- |
| multicore | Executes multiple MPI processes on one computer. |
| niodev | Uses Java NIO for communication between processes. |
| hybdev | Supports hybrid parallel execution. |
| native | Provides native MPI communication through JNI. |

Different devices are selected according to the execution environment and communication requirements.

## 4. Daemon Administration

MPJ Express uses daemons to manage distributed process execution.

Three Windows batch scripts were prepared for daemon management.

### 4.1 Start Daemon

File: `scripts/start_daemon.bat`

```bat
@echo off
set "MPJ_HOME=C:\MPJ"

echo Starting MPJ Express Daemon...
call "%MPJ_HOME%\bin\mpjdaemon.bat" -boot

pause
```

### 4.2 Check Daemon Status

File: `scripts/check_daemon.bat`

```bat
@echo off
set "MPJ_HOME=C:\MPJ"

echo Checking MPJ Express Daemon...
call "%MPJ_HOME%\bin\mpjdaemon.bat" -status

pause
```

### 4.3 Stop Daemon

File: `scripts/stop_daemon.bat`

```bat
@echo off
set "MPJ_HOME=C:\MPJ"

echo Stopping MPJ Express Daemon...
call "%MPJ_HOME%\bin\mpjdaemon.bat" -halt

pause
```

These scripts are intended to simplify daemon administration.

The supported daemon commands should be verified against the installed MPJ Express distribution.

## 5. Native C/C++ Compilation

Native compilation allows Java applications to interact with native code through the Java Native Interface (JNI).

### 5.1 Development Environment

The following components are required:

- Visual Studio Community
- C++ compiler (MSVC)
- MPJ Express native source files
- JDK JNI header files
- Microsoft MPI SDK and runtime

### 5.2 Visual Studio Project

A C++ Dynamic-Link Library project named `MPJNative` was created.

The MPJ native source files include:

```text
mpjdev_natmpjdev_Comm.c
mpjdev_natmpjdev_Group.c
mpjdev_natmpjdev_Intercomm.c
mpjdev_natmpjdev_NativeRecvRequest.c
mpjdev_natmpjdev_NativeSendRequest.c
```

Related header files were also identified and added.

### 5.3 JNI Requirements

The JDK provides header files required for native Java integration.

Example JDK include directories:

```text
C:\Program Files\Eclipse Adoptium\jdk-21.0.12.101-hotspot\include

C:\Program Files\Eclipse Adoptium\jdk-21.0.12.101-hotspot\include\win32
```

### 5.4 Microsoft MPI Requirements

Microsoft MPI provides the required development headers and libraries.

Important files include:

```text
mpi.h
msmpi.lib
```

The SDK and runtime are separate components.

The native DLL still requires correct include paths, linker configuration, compatible architecture, and all required source dependencies.

**Status:** The Visual Studio DLL project and Microsoft MPI installation were initiated. A working MPJ native DLL has not yet been verified.

## 6. JVM Configuration

JVM heap parameters control memory allocation.

| Parameter | Meaning |
| --- | --- |
| `-Xms256m` | Initial heap size of 256 MB |
| `-Xmx1024m` | Maximum heap size of 1024 MB |
| `-Xss1m` | Thread stack size of 1 MB |

These are example settings and should be selected according to system resources and application requirements.

## 7. Java Command-Line Arguments

Java applications receive command-line arguments through:

```java
public static void main(String[] args)
```

Example program:

```java
public class ArgumentDemo {
    public static void main(String[] args) {

        for (int i = 0; i < args.length; i++) {
            System.out.println(
                "Argument " + i + ": " + args[i]
            );
        }
    }
}
```

Execution:

```powershell
javac ArgumentDemo.java
java ArgumentDemo Hello MPJ 2026
```

Expected output:

```text
Argument 0: Hello
Argument 1: MPJ
Argument 2: 2026
```

JVM arguments control the virtual machine, whereas application arguments are received through `args[]`.

## 8. MPJ Express Logging

MPJ logging helps monitor execution and identify errors.

The configuration file is located at:

```text
C:\MPJ\conf\mpjexpress.conf
```

Logging properties may include:

```ini
mpjexpress.mpjdaemon.loglevel=OFF
mpjexpress.mpjrun.loglevel=OFF
mpjexpress.mpi.loglevel=OFF
```

For debugging, supported logging properties can be changed to `DEBUG` if they are present in the installed configuration.

Original settings should be restored after debugging if necessary.

## 9. Industry Applications

Cluster execution and native MPI communication are useful in:

- High-performance computing
- Scientific simulations
- Weather forecasting
- Large-scale numerical computation
- Distributed processing systems
## 11. Conclusion

This task introduces the configuration and management of MPJ Express cluster execution, device drivers, daemon administration, native compilation requirements, JVM parameters, Java arguments, and logging.

It also demonstrates the importance of configuring the correct dependencies when integrating Java with native MPI libraries.