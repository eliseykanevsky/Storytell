public class Home extends Place {
    private final Sty sty;

    public Home(String name, Sty sty) {
        super(name);
        this.sty = sty;
    }

    public Sty getSty() { return sty; }

    @Override
    public String describe() { return getName() + " с хлевом"; }
}
