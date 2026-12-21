/** Проверяемое исключение: принц не может заснуть, потому что не доверяет. */
public class SleepRefusedException extends Exception {
    private final String who;
    private final int trust;

    public SleepRefusedException(String who, int trust) {
        super();
        this.who = who;
        this.trust = trust;
    }

    @Override
    public String getMessage() {
        return who + " не смог заснуть: доверие " + trust + " из " + Prince.TRUST_TO_SLEEP + " необходимых";
    }
}
