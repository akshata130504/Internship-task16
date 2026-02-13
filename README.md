# Internship-task16

# 🚀 Java Developer Internship – Task 16  
## Executor Framework – Task Scheduler

## 📌 Project Objective
The objective of this task is to implement a **Task Scheduling Application** using Java's **Executor Framework**.  
This project replaces manual thread creation with `ExecutorService` and demonstrates efficient thread management, task execution, failure handling, and graceful shutdown.


## 🛠 Tools Used
- **Language:** Java  
- **IDE:** IntelliJ IDEA / Eclipse  
- **API:** java.util.concurrent (ExecutorService, Callable, Future)  
- **JDK Version:** Java 17 / Java 21  


## 📂 Project Structure
Java-Internship-Task-16
│
├── src
│ └── TaskSchedulerApp.java
│
└── README.md

## 🧩 Features Implemented
- Replaced manual thread creation with **ExecutorService**
- Created a **Fixed Thread Pool**
- Submitted multiple tasks using `invokeAll()`
- Monitored execution using **Future**
- Handled task failures gracefully
- Simulated real-world delay using `Thread.sleep()`
- Implemented **graceful shutdown**
- Measured total execution time for performance comparison

## ▶️ How to Run the Program

Compile and run:

     ```bash
     javac TaskSchedulerApp.java
     java TaskSchedulerApp

## 💻 Sample Output

=== Executor Framework Task Scheduler ===

Task 1 started by pool-1-thread-1

Task 2 started by pool-1-thread-2

Task 3 started by pool-1-thread-3

Task 1 completed

Task 2 completed

Task 3 completed

Task 4 failed: Error in Task 4

Task 5 completed

All tasks finished.

Total Execution Time: 2005 ms

## 🧠 Key Concepts Demonstrated

🔹 Why Executor Framework?

It manages threads efficiently by reusing them instead of creating new threads for each task.

🔹 Types of Thread Pools

FixedThreadPool

CachedThreadPool

SingleThreadExecutor

ScheduledThreadPool

🔹 Runnable vs Callable

Runnable	Callable

No return value	Returns result

Cannot throw checked exception	Can throw checked exception

🔹 What is Future?

Represents the result of an asynchronous computation and allows monitoring task completion.

🔹 Graceful Shutdown

shutdown() → Stops accepting new tasks

awaitTermination() → Waits for existing tasks to finish

shutdownNow() → Force shutdown if needed

## 🎯 Learning Outcomes

Understood Java Executor Framework

Learned thread pooling concepts

Implemented Callable and Future

Managed concurrency safely

Practiced graceful shutdown handling

Improved understanding of scalable multithreading
