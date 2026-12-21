/** Окружающая среда: время суток зависит от часа. */
public class Environment {
    private int hour;

    public Environment(int hour) { this.hour = hour % 24; }

    public void advance(int hours) { hour = (hour + hours) % 24; }

    public int getHour() { return hour; }

    public TimeOfDay timeOfDay() {
        if (hour >= 6 && hour < 18) return TimeOfDay.DAY;
        if (hour >= 18 && hour < 21) return TimeOfDay.DUSK;
        return TimeOfDay.NIGHT;
    }
}
