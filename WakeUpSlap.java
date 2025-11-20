import ru.ifmo.se.pokemon.*;

public final class WakeUpSlap extends PhysicalMove {
    public WakeUpSlap() {
        super(Type.FIGHTING, 70, 100);
    }

    @Override
    protected String describe() {
        return "использует Wake-Up Slap";
    }
}
