package Instructions;

import Exceptions.ParsserException;

public abstract class BinaryInstruction extends UnaryInstruction {
    private Operand seconedOperand;
    public BinaryInstruction()  {
    }

    public Operand seconedOperand() {
        return seconedOperand.clone();
    }

    public void setSeconedOperand(Operand operand) {
        this.seconedOperand = operand.clone();
    }
}
