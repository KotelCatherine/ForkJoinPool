package ru.itk;

import java.util.concurrent.RecursiveTask;

public class FactorialTask extends RecursiveTask<Long> {

    private final int n;

    public FactorialTask(int number) {
        this.n = number;
    }

    @Override
    protected Long compute() {

        if (n <= 1) {
            return 1L;
        }

        FactorialTask subtask = new FactorialTask(n - 1);

        subtask.fork();

        return n * subtask.join();

    }

}
