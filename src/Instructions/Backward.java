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

        String[][] board = VirtualMachine.board();

        for (int row = 0; row < operand().num(); row++) {
            Location nextLocation = newLocation.sub(new Location(1, 0));
            if (!Location.isInBoard(nextLocation, VirtualMachine.BOARD_SIZE)) {
                break;
            }

            newLocation = nextLocation;
            if (!VirtualMachine.isUp()) {
                board[newLocation.x()][newLocation.y()] = Color.valueOf(VirtualMachine.color()).toString() + VirtualMachine.PAINT;
            }
        }

        VirtualMachine.setPen(newLocation);
        VirtualMachine.setBoard(board);

        return index + 1;
    }
}
