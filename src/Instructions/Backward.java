package Instructions;

import Exceptions.ParsserException;
import IO.Color;
import Processor.Location;
import Processor.VirtualMachine;

public class Backward extends  UnaryInstruction {
    public Backward() throws ParsserException {
    }

    @Override
    public int operate(int index) {
        Location newLocation = new Location(VirtualMachine.pen());

        if (newLocation.x() >= VirtualMachine.BOARD_SIZE) {
            newLocation.setX(VirtualMachine.BOARD_SIZE - 1);
        }

        String[][] board = VirtualMachine.board();

        for (int row = 0; row < operand().num(); row++) {
            newLocation=newLocation.sub(new Location(1, 0));

                if (!VirtualMachine.isUp() && Location.isInBoard(newLocation,VirtualMachine.BOARD_SIZE)) {
                    board[newLocation.x()][newLocation.y()] = Color.valueOf(VirtualMachine.color()).toString() + VirtualMachine.PAINT;
                }
            }

        VirtualMachine.setPen(newLocation);
        VirtualMachine.setBoard(board);

        return index + 1;
    }
}
