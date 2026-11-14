package zombies;

import java.util.List;

// Vyhodnoceni nocniho najezdu: sila utoku vsech zombiku se porovna s celkovou obranou farmy.
// Obrana >= utok -> ubraneno. Jinak zombici prorazi (dusledky resi GameManager).
public class ZombieManager {

    // soucet sily utoku vlny pro dany den (0 = zombici ten den neutoci); pouziva i prikaz "stav"
    public int getAttackStrength(int day) {
        return ZombieWaveFactory.createWaveForDay(day).stream()
                .mapToInt(Zombie::getAttackPower)
                .sum();
    }

    public NightRaidResult resolveNightRaid(int day, DefenseStatus defense, boolean isFlooded) {
        List<Zombie> wave = ZombieWaveFactory.createWaveForDay(day);

        if (wave.isEmpty()) {
            return new NightRaidResult(false, true, 0, 0, "Dnes v noci byl klid, žádní zombíci se neobjevili.");
        }

        int attackStrength = getAttackStrength(day);
        int totalDefense = defense.getTotalDefense(isFlooded);

        StringBuilder log = new StringBuilder();
        log.append("=== NOČNÍ NÁJEZD ZOMBIES (Den ").append(day).append(") ===\n");
        log.append("Na farmu zaútočilo zombíků: ").append(wave.size())
                .append(" (celková síla útoku ").append(attackStrength).append(").\n");

        if (isFlooded && (defense.getElectricFences() > 0 || defense.getTurrets() > 0)) {
            log.append("UPOZORNĚNÍ: Záplava zkratovala elektrická obranná zařízení (ohrada a věže jsou nefunkční)!\n");
        }
        if (defense.getGuardDogs() > 0 && !defense.areDogsFed()) {
            log.append("UPOZORNĚNÍ: Hlídací psi mají hlad (došlo krmení) a nebrání pole!\n");
        }

        // vypis, cim ktera cast obrany prispela (aby hrac videl, co mu co dava)
        appendDefenseLine(log, "Hlídací psi", defense.getDogDefense());
        appendDefenseLine(log, "Dřevěné ploty", defense.getWoodenFenceDefense());
        appendDefenseLine(log, "Elektrické ohrady", defense.getElectricFenceDefense(isFlooded));
        appendDefenseLine(log, "Automatické věže", defense.getTurretDefense(isFlooded));
        appendDefenseLine(log, "Zbraně", defense.getWeaponDefense());
        log.append("Celková obrana farmy: ").append(totalDefense).append("\n");

        boolean defended = totalDefense >= attackStrength;
        if (defended) {
            log.append("Obrana útok odrazila. Úroda je v bezpečí!");
        } else {
            log.append("POZOR: Obrana nestačila, chybělo bodů: ").append(attackStrength - totalDefense)
                    .append(". Zombíci prorazili a vtrhli na pole!");
        }
        return new NightRaidResult(true, defended, attackStrength, totalDefense, log.toString());
    }

    private void appendDefenseLine(StringBuilder log, String label, int defense) {
        if (defense > 0) {
            log.append("- ").append(label).append(": +").append(defense).append("\n");
        }
    }
}
