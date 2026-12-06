package processor;

import exceptions.ParserException;
import instructions.*;
import io.Color;

import java.util.ArrayList;
import java.util.Locale;

import static io.IoOperations.normalizeName;

public class Parser {
  public static ArrayList<Instruction> parseTokens(String[][] codeSegment) throws ParserException {
    ArrayList<Instruction> instructions = new ArrayList<>();

    for (String[] tokens : codeSegment) {
      Class<?> instructionClass;
      Instruction instruction;
      try {
        instructionClass = Class.forName("instructions." + normalizeName(tokens[0]));
        instruction = (Instruction) instructionClass.getConstructor().newInstance();
      } catch (ReflectiveOperationException | LinkageError exception) {
        throw new ParserException("Instruction", tokens[0]);
      }

      if (instruction instanceof BinaryInstruction) {
        if (tokens.length != 3) {
          throw new ParserException("Operands", tokens[0]);
        }

        ((BinaryInstruction) instruction).setOperand(new Operand(tokens[1]));
        ((BinaryInstruction) instruction).setSecondOperand(new Operand(tokens[2]));

      } else if (instruction instanceof UnaryInstruction) {
        if (tokens.length != 2) {
          throw new ParserException("Operands", tokens[0]);
        }

        if (instruction instanceof Setcolor) {
          try {
            Color color = Color.valueOf(tokens[1].toUpperCase(Locale.ROOT));
            ((UnaryInstruction) instruction)
                .setOperand(new Operand(Integer.toString(color.getIndex())));
          } catch (IllegalArgumentException exception) {
            throw new ParserException("Instruction", tokens[1]);
          }
        } else {
          ((UnaryInstruction) instruction).setOperand(new Operand(tokens[1]));
        }
      } else {
        if (tokens.length != 1) {
          throw new ParserException("Operands", tokens[0]);
        }
      }

      instructions.add(instruction);
    }

    validateSyntax(instructions);
    return instructions;
  }

  private static void validateSyntax(ArrayList<Instruction> instructions) throws ParserException {
    if (instructions.isEmpty() || !(instructions.get(instructions.size() - 1) instanceof Eof)) {
      throw new ParserException("Instruction", "EOF");
    }

    int loopDepth = 0;
    for (int index = 0; index < instructions.size(); index++) {
      Instruction instruction = instructions.get(index);
      if (instruction instanceof Eof && index != instructions.size() - 1) {
        throw new ParserException("Instruction", "EOF");
      }
      if (instruction instanceof Loop) {
        loopDepth++;
      } else if (instruction instanceof Break) {
        if (loopDepth == 0) {
          throw new ParserException("Instruction", "break");
        }
        loopDepth--;
      }
    }

    if (loopDepth != 0) {
      throw new ParserException("Instruction", "loop");
    }
  }
}
