package Instructions;

import Exceptions.ParsserException;
import Processor.VirtualMachine;

public class Penup extends Instruction{
    public Penup() throws ParsserException {
        super();
    }

    @Override
    public int operate(int index) {
        VirtualMachine.setUp(true);

        return index+1;
    }
}
