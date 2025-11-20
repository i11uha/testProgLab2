import ru.ifmo.se.pokemon.*;

public final class DreamEater extends SpecialMove {
    public DreamEater() {
        super(Type.PSYCHIC, 100, 100);
    }

    @Override
    protected String describe() {
        return "использует Dream Eater";
    }

    @Override
    protected void applyOppDamage(Pokemon def, double damage) {
        if (def.getCondition() == Status.SLEEP) {
            super.applyOppDamage(def, damage);
        }
    }
}
