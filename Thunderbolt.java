import ru.ifmo.se.pokemon.*;

public final class Thunderbolt extends SpecialMove {
    public Thunderbolt() {
        super(Type.ELECTRIC, 90, 100);
    }

    @Override
    protected String describe() {
        return "использует Thunderbolt, есть шанс парализовать цель!";
    }

    @Override
    protected void applyOppEffects(Pokemon pokemon) {
        if (Math.random() <= 0.1) { // 10% chance of paralyzing the target
            Effect.paralyze(pokemon);
        }
    }
}
