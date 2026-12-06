package instructions;

import exceptions.ParserException;

public class Operand {
  private int num;

  public Operand(String num) throws ParserException {
    try {
      setNum(Integer.parseInt(num));
    } catch (Exception exception) {
      throw new ParserException("Operands", num);
    }
  }

  public Operand(Operand operand) {
    setNum(operand.num());
  }

  public Operand clone() {
    return new Operand(this);
  }

  public int num() {
    return num;
  }

  public Operand setNum(int num) {
    this.num = num;

    return this;
  }
}
