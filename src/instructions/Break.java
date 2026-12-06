package Instructions;

import Exceptions.ParsserException;
import Processor.VirtualMachine;

public class Break extends Instruction {
    public Break() throws ParsserException {
    }

    @Override
    public int operate(int index) {
        int loopIndex = findLoop(index);
        if (loopIndex < 0) {
            return index + 1;
        }

        Loop loop = (Loop) VirtualMachine.instructionIndexed(loopIndex);
        if (loop.remaining() > 0) {
            loop.decrement();
            return loopIndex + 1;
        }

        loop.reset();
        return index + 1;
    }

    private int findLoop(int index) {
        int depth = 0;
        for (int i = index - 1; i >= 0; i--) {
            if (VirtualMachine.instructionIndexed(i) instanceof Break) {
                depth++;
            } else if (VirtualMachine.instructionIndexed(i) instanceof Loop) {
                if (depth == 0) {
                    return i;
                }
                depth--;
            }
        }
        return -1;
    }
}
