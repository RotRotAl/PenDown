package Instructions;

import Exceptions.ParsserException;
import Processor.Location;
import Processor.VirtualMachine;

public class Jump extends BinaryInstruction {
  public Jump() throws ParsserException {
    super();
  }

  public Jump(Operand operand, Operand seconedOperand) throws ParsserException {
    super();

    setOperand(operand);
    setSeconedOperand(seconedOperand);
  }

  @Override
  public int operate(int index) {
    VirtualMachine.setPen(new Location(operand().num(), seconedOperand().num()));

    return index+1;
  }
}
