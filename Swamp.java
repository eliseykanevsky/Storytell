public class Swamp extends Place {
    private final Heather heather;

    public Swamp(String name, Heather heather) {
        super(name);
        this.heather = heather;
    }

    public Heather getHeather() { return heather; }

    @Override
    public String describe() { return getName() + ", где растёт душистый вереск"; }
}
