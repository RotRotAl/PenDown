package instructions;

import exceptions.ParserException;
import processor.Location;
import processor.VirtualMachine;

public class Jump extends BinaryInstruction {
  public Jump() throws ParserException {
    super();
  }

  public Jump(Operand operand, Operand secondOperand) throws ParserException {
    super();

    setOperand(operand);
    setSecondOperand(secondOperand);
  }

  @Override
  public int operate(int index) {
    VirtualMachine.setPen(new Location(operand().num(), secondOperand().num()));

    return index+1;
  }
}
