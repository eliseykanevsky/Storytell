public interface Sleeper {
    void sleep(Environment env, int hours) throws SleepRefusedException;
    void wakeUp(Environment env);
    boolean isAsleep();
}
