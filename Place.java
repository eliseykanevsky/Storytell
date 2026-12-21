import java.util.Objects;

public abstract class Place {
    private final String name;

    protected Place(String name) { this.name = name; }

    public String getName() { return name; }

    public abstract String describe();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        return name.equals(((Place) o).name);
    }

    @Override
    public int hashCode() { return Objects.hash(getClass(), name); }

    @Override
    public String toString() { return getClass().getSimpleName() + "{name=" + name + "}"; }
}
