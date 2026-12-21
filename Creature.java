import java.util.Objects;

public abstract class Creature {
    protected final String name;
    protected Mood mood;
    protected Place location;

    protected Creature(String name, Place location, Mood mood) {
        this.name = name;
        this.location = location;
        this.mood = mood;
    }

    /** Свойственное существу действие; текст — лишь побочный эффект изменения состояния. */
    public abstract void perform(Environment env);

    public void moveTo(Place place) {
        this.location = place;
        System.out.println(name + " оказался: " + place.describe());
    }

    protected void disappear() { this.location = null; }

    public void setMood(Mood mood) { this.mood = mood; }

    public Mood getMood() { return mood; }

    public String getName() { return name; }

    public Place getLocation() { return location; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        return name.equals(((Creature) o).name);
    }

    @Override
    public int hashCode() { return Objects.hash(getClass(), name); }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{name=" + name + ", mood=" + mood.getLabel()
                + ", location=" + (location == null ? "неизвестно" : location.getName()) + "}";
    }
}
