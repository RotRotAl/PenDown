package Instructions;

import Exceptions.ParsserException;

import java.util.Optional;

public abstract class UnaryInstruction extends Instruction {
    private Operand operand;
    public UnaryInstruction()  {
    }

    public Operand operand() {
        return operand.clone();
    }

    public void setOperand(Operand operand) {
        this.operand = operand.clone();
    }
}
