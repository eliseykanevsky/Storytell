import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        // Вывод всегда в UTF-8, независимо от локали сервера
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        Random rnd = args.length > 0 ? new Random(Long.parseLong(args[0])) : new Random();
        Environment env = new Environment(10 + rnd.nextInt(6));

        Swamp swamp = new Swamp("Болото", new Heather(50 + rnd.nextInt(50)));
        Home home = new Home("Королевский двор", new Sty("Хлев", 150));
        Prince prince = new Prince("Принц", swamp, rnd.nextInt(40));
        GiantDaughter daughter = new GiantDaughter("Великанова дочь", swamp, 10 + rnd.nextInt(30), rnd);

        System.out.println("=== Начало: " + prince + " ===");
        prince.perform(env);

        // Убеждение: до трёх попыток
        boolean slept = false;
        for (int attempt = 1; attempt <= 3 && !slept; attempt++) {
            daughter.comfort(prince);
            if (!prince.isLyingDown()) prince.lieDown(swamp.getHeather());
            try {
                prince.sleep(env, 3 + rnd.nextInt(8));
                slept = true;
            } catch (SleepRefusedException e) {
                System.out.println(e.getMessage() + " (попытка " + attempt + ")");
            }
        }

        // Пока принц спит, дочь великана строит крышу
        if (slept) {
            int count = rnd.nextInt(13);
            try {
                daughter.summonBirds(home.getSty(), count, env);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage() + ", зовёт снова.");
                daughter.summonBirds(home.getSty(), 1 + rnd.nextInt(12), env);
            }
            daughter.perform(env);
            prince.wakeUp(env);
        } else {
            System.out.println(prince.getName() + " так и не уснул, а " + daughter.getName() + " потеряла терпение.");
            daughter.perform(env);
        }

        // Возвращение домой
        try {
            prince.returnHome(home);
        } catch (RoofNotReadyException e) {
            System.out.println(e.getMessage());
            prince.setMood(Mood.SAD);
        }

        System.out.println("=== Конец: " + prince + "; " + home.getSty() + " ===");
    }
}
