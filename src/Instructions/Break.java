package Instructions;

import Exceptions.ParsserException;

public class Break extends Instruction {
    public Break() throws ParsserException {
    }

    @Override
    public int operate(int index) {
        return 0;
    }
}
