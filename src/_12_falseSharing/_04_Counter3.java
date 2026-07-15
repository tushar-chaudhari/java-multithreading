package _12_falseSharing;

@jdk.internal.vm.annotation.Contended
public class _04_Counter3 {
    public volatile long count1 = 0;
    //padding bytes
    public volatile long count2 = 0;
    //padding bytes
    public volatile long count3 = 0;
    //padding bytes
}