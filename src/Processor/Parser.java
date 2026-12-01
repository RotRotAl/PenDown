package Processor;

import Exceptions.ParsserException;
import IO.Color;
import Instructions.*;

import java.awt.*;
import java.util.ArrayList;

import static IO.IoOperations.normliseName;

public class Parser {
  public static ArrayList<Instruction> parseTokens(String[][] codeSegment) throws ParsserException {
    ArrayList<Instruction> instructions = new ArrayList<>();

    for (String[] toknes : codeSegment) {
      Class instractionClass;
      Instruction instruction;
      try {
        instractionClass = Class.forName("Instructions." + normliseName(toknes[0]));
        instruction = (Instruction) instractionClass.getConstructor().newInstance();
      } catch (Exception exception) {
        throw new ParsserException("Instruction", toknes[0]);
      }

      if (instruction instanceof BinaryInstruction) {
        if (toknes.length != 3) {
          throw new ParsserException("Opernds", toknes[0]);
        }

        ((BinaryInstruction) instruction).setOperand(new Operand(toknes[1]));
        ((BinaryInstruction) instruction).setSeconedOperand(new Operand(toknes[2]));

      } else if (instruction instanceof UnaryInstruction) {
        if (toknes.length != 2) {
          throw new ParsserException("Opernds", toknes[0]);
        }

        if (instruction instanceof Setcolor){
          try {
            Color color= Color.valueOf(toknes[1].toUpperCase());
            ((UnaryInstruction) instruction).setOperand(new Operand(Integer.toString(color.getIndex())));
          } catch (IllegalArgumentException exception) {
            throw new ParsserException("Instruction", toknes[1]);
          }
        } else {
          ((UnaryInstruction) instruction).setOperand(new Operand(toknes[1]));
        }
      } else {
        if (toknes.length != 1) {
          throw new ParsserException("Opernds", toknes[0]);
        }
      }

      instructions.add(instruction);
    }

    return instructions;
  }
}
