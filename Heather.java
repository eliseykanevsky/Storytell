import java.util.Objects;

public class Heather {
    private final int fragrance;

    public Heather(int fragrance) { this.fragrance = fragrance; }

    public int getFragrance() { return fragrance; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        return fragrance == ((Heather) o).fragrance;
    }

    @Override
    public int hashCode() { return Objects.hash(fragrance); }

    @Override
    public String toString() { return "Heather{fragrance=" + fragrance + "}"; }
}
