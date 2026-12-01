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
