package instructions;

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
