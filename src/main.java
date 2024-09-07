import Exceptions.ParsserException;
import Exceptions.ScannerException;
import Processor.VirtualMachine;

import java.io.IOException;

public class main {
    public static void main(String[] args) throws ScannerException, ParsserException, IOException, InterruptedException {

            VirtualMachine.run("C:\\Users\\Rotem\\IdeaProjects\\Paint\\src\\test.txt");

    }
}
