import java.util.concurrent.*;
import java.util.*;

/*
 * Task 16: Executor Framework – Task Scheduler
 */
public class TaskSchedulerApp {

    public static void main(String[] args) throws Exception {

        System.out.println("=== Executor Framework Task Scheduler ===");

        // 1️⃣ Create Fixed Thread Pool
        ExecutorService executor = Executors.newFixedThreadPool(3);

        long startTime = System.currentTimeMillis();

        // 2️⃣ Create Callable Tasks
        List<Callable<String>> tasks = new ArrayList<>();

        for (int i = 1; i <= 5; i++) {
            int taskId = i;

            tasks.add(() -> {
                try {
                    System.out.println("Task " + taskId + " started by "
                            + Thread.currentThread().getName());

                    Thread.sleep(1000); // simulate work

                    if (taskId == 4) {
                        throw new RuntimeException("Error in Task " + taskId);
                    }

                    return "Task " + taskId + " completed";
                } catch (Exception e) {
                    return "Task " + taskId + " failed: " + e.getMessage();
                }
            });
        }

        // 3️⃣ Submit Tasks & Collect Futures
        List<Future<String>> results = executor.invokeAll(tasks);

        // 4️⃣ Monitor Task Execution
        for (Future<String> future : results) {
            System.out.println(future.get());
        }

        // 5️⃣ Graceful Shutdown
        executor.shutdown();

        if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
            executor.shutdownNow();
        }

        long endTime = System.currentTimeMillis();

        System.out.println("\nAll tasks finished.");
        System.out.println("Total Execution Time: "
                + (endTime - startTime) + " ms");
    }
}
