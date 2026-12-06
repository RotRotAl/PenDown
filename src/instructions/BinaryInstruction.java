package instructions;

public abstract class BinaryInstruction extends UnaryInstruction {
    private Operand secondOperand;
    public BinaryInstruction()  {
    }

    public Operand secondOperand() {
        return secondOperand.clone();
    }

    public void setSecondOperand(Operand operand) {
        this.secondOperand = operand.clone();
    }
}
