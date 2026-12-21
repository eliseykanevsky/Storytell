import java.util.ArrayList;
import java.util.Random;

public class GiantDaughter extends Creature implements Comforter {
    private static final String[] SPECIES = {"дрозд", "сорока", "павлин", "фазан", "попугай", "сойка"};

    private final int power;
    private final Random rnd;
    private final ArrayList<Bird> flock = new ArrayList<>();

    public GiantDaughter(String name, Place location, int power, Random rnd) {
        super(name, location, Mood.CALM);
        this.power = power;
        this.rnd = rnd;
    }

    @Override
    public void comfort(Prince prince) {
        System.out.println(name + ": «Не горюй! Я же говорила, что всё будет хорошо. Приляг на душистый вереск и спи.»");
        prince.listen(power + rnd.nextInt(21));
    }

    public void summonBirds(Sty sty, int count, Environment env) {
        if (count <= 0) throw new IllegalArgumentException("Нельзя позвать " + count + " птиц");
        for (int i = 0; i < count; i++) {
            Bird bird = new Bird(SPECIES[rnd.nextInt(SPECIES.length)] + "-" + (flock.size() + 1), sty, rnd);
            flock.add(bird);
            bird.perform(env);
        }
        System.out.println(name + " созвала птиц: " + count + ". На кровле уже " + sty.getFeatherCount() + " перьев.");
    }

    public int flockSize() { return flock.size(); }

    @Override
    public void perform(Environment env) {
        disappear();
        System.out.println(name + " ушла, не оставив следа.");
    }
}
