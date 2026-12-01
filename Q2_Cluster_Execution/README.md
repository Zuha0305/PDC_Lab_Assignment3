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