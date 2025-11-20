import ru.ifmo.se.pokemon.*;

public final class DoubleTeam extends StatusMove {
    public DoubleTeam() {
        super(Type.NORMAL, 0, 0); // acuuracy zero means pokemon always hits
    }

    @Override
    protected String describe() {
        return "использует Double Team, увеличивая свое уклонение!";
    }

    @Override
    protected void applySelfEffects(Pokemon pokemon) {
        pokemon.setMod(Stat.EVASION, 1);
    }
}
