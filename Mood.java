public enum Mood {
    SAD("печален"), ANXIOUS("встревожен"), CALM("спокоен"), AMAZED("поражён");

    private final String label;

    Mood(String label) { this.label = label; }

    public String getLabel() { return label; }
}
