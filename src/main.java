import Exceptions.ParsserException;
import Exceptions.ScannerException;
import IO.IoOperations;
import Processor.VirtualMachine;

import java.io.IOException;

public class main {
  public static void main(String[] args) {
    while (true) {
      try {
        VirtualMachine.run(IoOperations.getInput("Enter the path"));
      } catch (Exception exception) {
        System.err.println(exception.toString());
      }
    }
  }
}
