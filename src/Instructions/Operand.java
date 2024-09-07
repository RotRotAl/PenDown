package Instructions;

import Exceptions.ParsserException;
import Exceptions.ScannerException;

public class Operand {
  private int num;

  public Operand(String num) throws ParsserException {
    try {
      setNum(Integer.parseInt(num));
    } catch (Exception exception) {
      throw new ParsserException("Opernds", num);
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
