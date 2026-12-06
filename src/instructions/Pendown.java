package instructions;

import exceptions.ParserException;
import processor.VirtualMachine;

public class Pendown extends Instruction{

    public Pendown() throws ParserException {
        super();
    }

    @Override
    public int operate(int index) {
        VirtualMachine.setUp(false);

        return index+1;
    }
}
