package instructions;

import exceptions.ParserException;

public class Eof extends Instruction{
    public Eof() throws ParserException {
    }

    @Override
    public int operate(int index) {
        return 0;
    }
}
