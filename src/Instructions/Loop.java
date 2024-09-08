package Instructions;

import Processor.VirtualMachine;

public class Loop extends UnaryInstruction{
    @Override
    public int operate(int index) {

        if(operand().num()<=0){
            return index+1;
        }

        if(VirtualMachine.instructionIndexed(index) instanceof Break){
            setOperand(operand().setNum(operand().num()-1));

            return findStart(index)+1;
        }
        else {
            return index++;
        }
    }

    private int findStart(int index){
        while (!(VirtualMachine.instructionIndexed(index) instanceof Loop)){
            index--;
        }

        return index;
    }
}
