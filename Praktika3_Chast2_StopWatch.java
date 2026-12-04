public class Praktika3_Chast2_StopWatch {
    private long startTime;
    private long endTime;

    public Praktika3_Chast2_StopWatch() {
        startTime = System.currentTimeMillis();
        endTime = startTime;
    }

    public long getStartTime() {
        return startTime;
    }

    public long getEndTime() {
        return endTime;
    }

    public void start() {
        startTime = System.currentTimeMillis();
    }

    public void stop() {
        endTime = System.currentTimeMillis();
    }

    public long getElapsedTime() {
        return endTime - startTime;
    }
}
