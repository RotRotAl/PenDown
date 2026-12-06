package instructions;

import exceptions.ParserException;
import processor.VirtualMachine;

public class Penup extends Instruction{
    public Penup() throws ParserException {
        super();
    }

    @Override
    public int operate(int index) {
        VirtualMachine.setUp(true);

        return index+1;
    }
}
