package Instructions;

import Exceptions.ParsserException;
import Processor.VirtualMachine;

public class Pendown extends Instruction{

    public Pendown() throws ParsserException {
        super();
    }

    @Override
    public int operate(int index) {
        VirtualMachine.setUp(false);

        return index+1;
    }
}
