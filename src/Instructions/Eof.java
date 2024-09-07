package Instructions;

import Exceptions.ParsserException;

public class Eof extends Instruction{
    public Eof() throws ParsserException {
    }

    @Override
    public int operate(int index) {
        return 0;
    }
}
