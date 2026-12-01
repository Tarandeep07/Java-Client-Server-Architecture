# Java Client-Server Architecture

A progressive study of TCP client-server design in Java, comparing sequential, thread-per-client, and thread-pool approaches to concurrent request handling.

---

## Table of Contents

- [Overview](#overview)
- [Projects](#projects)
- [Architecture Comparison](#architecture-comparison)
- [Tech Stack](#tech-stack)
- [Key Concepts](#key-concepts)
- [Getting Started](#getting-started)
- [Learning Objectives](#learning-objectives)
- [Author](#author)

---

## Overview

This repository contains four implementations of a Java TCP client-server application. Each project builds on the previous one, showing how the choice of concurrency model affects scalability, resource usage, and responsiveness.

The progression is:

1. Sequential handling of one client at a time
2. One dedicated thread per client
3. A bounded pool of reusable worker threads
4. A practical application of the thread pool model: serving file contents to clients

---

## Projects

### 01 — Single-Threaded Server
A baseline implementation built on `ServerSocket` and `Socket`.

- Accepts and processes client connections one at a time
- Demonstrates the fundamentals of TCP communication
- Illustrates the limitation of blocking, sequential request handling

### 02 — Multi-Threaded Server
A thread-per-connection model.

- Spawns a new `Thread` for each incoming client
- Enables multiple clients to be served concurrently
- Introduces thread creation, execution, and lifecycle concepts

### 03 — Thread Pool Server
A bounded-concurrency model using `ExecutorService`.

- Uses a fixed thread pool to process client requests
- Reuses worker threads, avoiding per-connection thread creation overhead
- Provides predictable resource consumption under load

### 04 — File Reader Server-to-Client
A practical application of the thread pool architecture.

- Reads data from a local text file on the server
- Streams file contents to connected clients over TCP
- Handles multiple concurrent clients through a thread pool

---

## Architecture Comparison

| Project | Concurrency Model | Concurrent Clients | Resource Control |
|---|---|---|---|
| 01 Single-Threaded | None (sequential) | No | Minimal overhead |
| 02 Multi-Threaded | Thread per client | Yes | Unbounded thread growth |
| 03 Thread Pool | Fixed worker pool | Yes | Bounded and reusable |
| 04 File Reader | Fixed worker pool | Yes | Bounded and reusable |

---

## Tech Stack

- **Language:** Java
- **Networking:** TCP sockets (`ServerSocket`, `Socket`)
- **Concurrency:** `Thread`, `ExecutorService`, fixed thread pools
- **I/O:** `BufferedReader`, `PrintWriter`, file I/O

---

## Key Concepts

- Client-server architecture
- TCP communication and socket lifecycle
- Concurrent request handling
- Thread lifecycle and management
- Thread pool configuration and reuse
- Deterministic resource cleanup with try-with-resources

---

## Getting Started

### Prerequisites

- Java Development Kit (JDK) 8 or later

### Run a Project

1. Clone the repository:
   ```bash
   git clone <repository-url>
   cd <repository-name>
   ```

2. Navigate to the desired project folder:
   ```bash
   cd <project-folder>
   ```

3. Compile the sources:
   ```bash
   javac Server.java Client.java
   ```

4. Start the server:
   ```bash
   java Server
   ```

5. In a separate terminal, start the client:
   ```bash
   java Client
   ```

> **Note:** The server must be running before any client is started. To observe concurrent behavior, launch multiple clients from separate terminals.

---

## Learning Objectives

- Understand how TCP client-server communication works in Java
- Compare how different threading strategies affect connection handling
- Recognize the trade-offs between simplicity, scalability, and resource usage
- Apply Java's concurrency utilities to manage multiple client requests

---

## Author

Java backend development · Socket programming · Multithreading
