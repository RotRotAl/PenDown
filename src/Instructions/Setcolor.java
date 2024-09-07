package Instructions;

import IO.Color;
import Processor.VirtualMachine;

import java.util.Arrays;
import java.util.stream.Stream;

public class Setcolor extends UnaryInstruction {
  @Override
  public int operate(int index) {
  Color color =
      Color.values()[operand().num()];

    VirtualMachine.setColor(color.name());

    return index + 1;
  }
}
