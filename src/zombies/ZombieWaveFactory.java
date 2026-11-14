package zombies;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

// Sestavuje nocni vlnu zombiku podle dne: cim pozdeji, tim vic zombiku a silnejsi druhy.
public class ZombieWaveFactory {

    public static final int FIRST_RAID_DAY = 10; // do 10. dne zombici neutoci

    private static final Random RANDOM = new Random();
    private static boolean randomAttacks = true; // testy si nahodu vypnou, aby byly spolehlive

    public static void setRandomAttacks(boolean enabled) {
        randomAttacks = enabled;
    }

    // nocni vlna: po 10. dni prijde jen s 50% sanci (hazi se pri kazdem zavolani)
    public static List<Zombie> createWaveForDay(int day) {
        if (randomAttacks && RANDOM.nextBoolean()) {   // nextBoolean() = 50 % true, 50 % false
            return new ArrayList<>();                  // dnes v noci klid
        }
        return buildWave(day);
    }

    // vlna BEZ nahody: jak silny utok prijde, POKUD zombici prijdou (pouziva "stav")
    public static List<Zombie> buildWave(int day) {
        List<Zombie> wave = new ArrayList<>();
        if (day < FIRST_RAID_DAY) {
            return wave;
        }

        int baseCount = 1 + ((day - FIRST_RAID_DAY) / 3);

        for (int i = 1; i <= baseCount; i++) {
            if (day >= 25 && i % 3 == 0) {
                wave.add(new Zombie("Obrněný Zombie #" + i, 6 + (day / 2)));
            } else if (day >= 15 && i % 2 == 0) {
                wave.add(new Zombie("Běžec #" + i, 4 + (day / 3)));
            } else {
                wave.add(new Zombie("Chodec #" + i, 2 + (day / 4)));
            }
        }
        return wave;
    }
}