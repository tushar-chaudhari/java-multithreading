package _15_JavaForkJoinPoolExample;

import java.util.concurrent.RecursiveAction;

public class _01_MyRecursiveAction extends RecursiveAction {
    private long workLoad = 0;
    public _01_MyRecursiveAction(long workLoad) {
        this.workLoad = workLoad;
    }

    @Override
    protected void compute() {
        //if work is above threshold, break tasks up into smaller tasks
        if(this.workLoad > 16) {
            System.out.println("Splitting workLoad : " + this.workLoad);
            long workload1 = this.workLoad / 2;
            long workload2 = this.workLoad - workload1;
            _01_MyRecursiveAction subtask1 = new _01_MyRecursiveAction(workload1);
            _01_MyRecursiveAction subtask2 = new _01_MyRecursiveAction(workload2);
            subtask1.fork();
            subtask2.fork();
        } else {
            System.out.println("Doing workLoad myself: " + this.workLoad);
        }
    }
}