import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/** Хлев с крышей из птичьих перьев. */
public class Sty {
    private final String name;
    private final int requiredFeathers;
    private final ArrayList<Feather> roof = new ArrayList<>();

    public Sty(String name, int requiredFeathers) {
        this.name = name;
        this.requiredFeathers = requiredFeathers;
    }

    public void addFeathers(List<Feather> feathers) { roof.addAll(feathers); }

    public int getFeatherCount() { return roof.size(); }

    public void inspectRoof() throws RoofNotReadyException {
        if (roof.size() < requiredFeathers) {
            throw new RoofNotReadyException(roof.size(), requiredFeathers);
        }
    }

    public Set<FeatherColor> colors() {
        Set<FeatherColor> set = EnumSet.noneOf(FeatherColor.class);
        for (Feather f : roof) set.add(f.color());
        return set;
    }

    public String getName() { return name; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Sty s = (Sty) o;
        return requiredFeathers == s.requiredFeathers && name.equals(s.name);
    }

    @Override
    public int hashCode() { return Objects.hash(name, requiredFeathers); }

    @Override
    public String toString() {
        return "Sty{name=" + name + ", feathers=" + roof.size() + "/" + requiredFeathers + "}";
    }
}
