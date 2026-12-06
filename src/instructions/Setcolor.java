package instructions;

import io.Color;
import processor.VirtualMachine;

public class Setcolor extends UnaryInstruction {
  @Override
  public int operate(int index) {
  Color color =
      Color.values()[operand().num()];

    VirtualMachine.setColor(color.name());

    return index + 1;
  }
}
