package Instructions;

import Exceptions.ParsserException;

public abstract class Instruction {

    public Instruction() {
    }

    public abstract int operate (int index);
}
