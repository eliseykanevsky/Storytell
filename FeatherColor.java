public enum FeatherColor {
    RED("красный"), ORANGE("оранжевый"), YELLOW("жёлтый"), GREEN("зелёный"), BLUE("голубой"), VIOLET("фиолетовый");

    private final String label;

    FeatherColor(String label) { this.label = label; }

    public String getLabel() { return label; }
}
