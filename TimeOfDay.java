public enum TimeOfDay {
    DAY("день уже клонился к вечеру, но было ещё светло"),
    DUSK("сумерки уже спускались на болото"),
    NIGHT("на болото давно опустилась ночь");

    private final String phrase;

    TimeOfDay(String phrase) { this.phrase = phrase; }

    public String getPhrase() { return phrase; }
}
