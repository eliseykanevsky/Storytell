import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Bird extends Creature {
    private final Sty target;
    private final Random rnd;

    public Bird(String name, Sty target, Random rnd) {
        super(name, null, Mood.CALM);
        this.target = target;
        this.rnd = rnd;
    }

    public List<Feather> pluck() {
        int n = 20 + rnd.nextInt(30);
        FeatherColor[] colors = FeatherColor.values();
        List<Feather> feathers = new ArrayList<>();
        for (int i = 0; i < n; i++) feathers.add(new Feather(colors[rnd.nextInt(colors.length)]));
        return feathers;
    }

    /** Птица летит к хлеву и отдаёт перья на крышу. */
    @Override
    public void perform(Environment env) { target.addFeathers(pluck()); }
}
