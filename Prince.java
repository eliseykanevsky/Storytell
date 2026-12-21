public class Prince extends Creature implements Sleeper {
    public static final int TRUST_TO_SLEEP = 50;

    private int trust;
    private boolean asleep;
    private Heather bed;

    public Prince(String name, Place location, int trust) {
        super(name, location, Mood.SAD);
        this.trust = trust;
    }

    @Override
    public void perform(Environment env) {
        System.out.println(name + " " + mood.getLabel() + " и не знает, что его ждёт.");
    }

    public void listen(int persuasion) {
        if (persuasion < 0) throw new IllegalArgumentException("Убеждение не может быть отрицательным");
        trust = Math.min(100, trust + persuasion);
        mood = trust >= TRUST_TO_SLEEP ? Mood.CALM : Mood.ANXIOUS;
        System.out.println(name + " слушает; теперь он " + mood.getLabel() + " (доверие " + trust + ").");
    }

    public void lieDown(Heather heather) {
        this.bed = heather;
        System.out.println(name + " лёг на душистый вереск (аромат " + heather.getFragrance() + ").");
    }

    public boolean isLyingDown() { return bed != null; }

    @Override
    public void sleep(Environment env, int hours) throws SleepRefusedException {
        if (bed == null) throw new IllegalStateException(name + " не может спать без постели");
        if (trust < TRUST_TO_SLEEP) throw new SleepRefusedException(name, trust);
        asleep = true;
        env.advance(hours);
        System.out.println(name + " послушался, хоть и подумал, что, проснувшись, встретит свой конец, "
                + "и заснул крепким сном на " + hours + " ч.");
    }

    @Override
    public void wakeUp(Environment env) {
        asleep = false;
        bed = null;
        System.out.println("Когда " + name + " проснулся, " + env.timeOfDay().getPhrase()
                + ", а великановой дочери и след простыл.");
    }

    @Override
    public boolean isAsleep() { return asleep; }

    public void returnHome(Home home) throws RoofNotReadyException {
        moveTo(home);
        Sty sty = home.getSty();
        sty.inspectRoof();
        mood = Mood.AMAZED;
        System.out.println(name + " диву дался: " + sty.getName() + " уже покрыт кровлей из " + sty.getFeatherCount()
                + " перьев, отливающих цветами: " + sty.colors().stream().map(FeatherColor::getLabel).toList());
    }
}
