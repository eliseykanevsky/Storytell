/** Проверяемое исключение: крыша хлева не достроена. */
public class RoofNotReadyException extends Exception {
    private final int have;
    private final int need;

    public RoofNotReadyException(int have, int need) {
        super();
        this.have = have;
        this.need = need;
    }

    @Override
    public String getMessage() {
        return "Крыша не готова: перьев " + have + ", а нужно " + need;
    }
}
