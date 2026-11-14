package zombies;

// Jeden zombik v nocni vlne: jmeno (pro vypis) a sila utoku.
public class Zombie {
    private final String name;
    private final int attackPower;

    public Zombie(String name, int attackPower) {
        this.name = name;
        this.attackPower = attackPower;
    }

    public String getName() {
        return name;
    }

    public int getAttackPower() {
        return attackPower;
    }
}
