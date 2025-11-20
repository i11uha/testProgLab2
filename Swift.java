import ru.ifmo.se.pokemon.*;

public final class Swift extends SpecialMove {
    public Swift() {
        super(Type.NORMAL, 60, 0); 
    }

    @Override
    protected String describe() {
        return "использует Swift, атака, которая никогда не промахивается!";
    }
}
