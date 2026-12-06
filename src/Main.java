import io.IoOperations;
import processor.VirtualMachine;

public class Main {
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
