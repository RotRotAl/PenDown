package instructions;

import processor.VirtualMachine;

public class Loop extends UnaryInstruction{
    private int remaining = -1;

    @Override
    public int operate(int index) {
        if (remaining < 0) {
            remaining = operand().num();
        }

        if (remaining <= 0) {
            remaining = -1;
            return findBreak(index) + 1;
        }

        remaining--;
        return index + 1;
    }

    public int remaining() {
        return remaining;
    }

    public void reset() {
        remaining = -1;
    }

    public void decrement() {
        if (remaining > 0) {
            remaining--;
        }
    }

    private int findBreak(int index) {
        int depth = 0;
        for (int i = index + 1; i < VirtualMachine.codeSegment().length; i++) {
            if (VirtualMachine.instructionIndexed(i) instanceof Loop) {
                depth++;
            } else if (VirtualMachine.instructionIndexed(i) instanceof Break) {
                if (depth == 0) {
                    return i;
                }
                depth--;
            }
        }
        throw new IllegalStateException("loop instruction has no matching break");
    }
}
