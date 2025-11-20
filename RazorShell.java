import ru.ifmo.se.pokemon.*;

public final class RazorShell extends PhysicalMove {
    public RazorShell() {
        super(Type.WATER, 75, 95);
    }

    @Override
    protected String describe() {
        return "использует Razor Shell, есть шанс снизить защиту цели!";
    }

    @Override
    protected void applyOppEffects(Pokemon pokemon) {
        if (Math.random() <= 0.5) { // 50% chance to lower defense
            pokemon.setMod(Stat.DEFENSE, -1);
        }
    }
}
