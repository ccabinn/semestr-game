package zombies;

// Vysledek jedne noci: jestli zombici prisli, jestli obrana vydrzela a s jakymi cisly.
public class NightRaidResult {
    private final boolean attackOccurred;
    private final boolean defenseSuccessful;
    private final int attackStrength;   // soucet sily utoku vsech zombiku
    private final int defenseStrength;  // soucet obrany farmy (psi, ploty, ohrady, veze, zbrane)
    private final String summaryLog;

    public NightRaidResult(boolean attackOccurred, boolean defenseSuccessful,
                           int attackStrength, int defenseStrength, String summaryLog) {
        this.attackOccurred = attackOccurred;
        this.defenseSuccessful = defenseSuccessful;
        this.attackStrength = attackStrength;
        this.defenseStrength = defenseStrength;
        this.summaryLog = summaryLog;
    }

    public boolean isAttackOccurred() { return attackOccurred; }
    public boolean isDefenseSuccessful() { return defenseSuccessful; }
    public int getAttackStrength() { return attackStrength; }
    public int getDefenseStrength() { return defenseStrength; }
    public String getSummaryLog() { return summaryLog; }
}
