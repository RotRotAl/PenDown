package processor;

import exceptions.ParserException;
import exceptions.ScannerException;
import io.Color;
import io.IoOperations;
import instructions.Eof;
import instructions.Instruction;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

public class VirtualMachine {
  public static final int BOARD_SIZE = 10;
  private static String[][] board;
  private static Location pen;
  private static boolean isUp;
  private static String color;
  private static String[][] codeSegment;
  private static ArrayList<Instruction> instructions;
  public final static char PAINT = '⯀';
  private static int instructionIndex;

  public static void run(String path)
      throws IOException, ParserException, ScannerException, InterruptedException {
    final char EMPTY = ' ';

    pen = new Location(0, 0);
    isUp = false;
    color = Color.BLACK.name();
    codeSegment = new String[0][];
    instructions = new ArrayList<>();
    instructionIndex = 0;
    board = new String[BOARD_SIZE][BOARD_SIZE];

    for (String[] row : board) {
      Arrays.fill(row, EMPTY + "");
    }

    setCodeSegment(Scanner.tokenize(IoOperations.readFile(path)));
    setInstructions(Parser.parseTokens(codeSegment()));

    if (instructions.isEmpty()
        || !(instructions.get(instructions.size() - 1) instanceof Eof)) {
      throw new ParserException("Instruction", "EOF");
    }

    while (VirtualMachine.instructionIndex() < instructions().size()
        && !(instructions().get(VirtualMachine.instructionIndex()) instanceof Eof)) {
      Instruction instruction = instructions().get(VirtualMachine.instructionIndex());
      setInstructionIndex(instruction.operate(instructionIndex()));

      IoOperations.matrixPrint(board());
      Thread.sleep(500);
    }

    IoOperations.matrixPrint(board());
    System.out.print("\033[0m");
  }

  public static String[][] board() {
    return board;
  }

  public static void setBoard(String[][] newBoard) {
    board = newBoard.clone();
  }

  public static Location pen() {
    return pen;
  }

  public static void setPen(Location newPen) {
    pen = newPen.clone();
  }

  public static boolean isUp() {
    return isUp;
  }

  public static void setUp(boolean up) {
    isUp = up;
  }

  public static String color() {
    return color.toUpperCase();
  }

  public static void setColor(String newColor) {
    color = newColor;
  }

  public static String[][] codeSegment() {
    return codeSegment.clone();
  }

  protected static void setCodeSegment(String[][] code) {
    codeSegment = code;
  }

  protected static ArrayList<Instruction> instructions() {
    return new ArrayList<>(instructions);
  }

  protected static void setInstructions(ArrayList<Instruction> instructions) {
    VirtualMachine.instructions = new ArrayList<>(instructions);
  }

  public static int instructionIndex() {
    return instructionIndex;
  }

  public static Instruction instructionIndexed(int index) {
    return instructions().get(index);
  }

  public static void setInstructionIndex(int instructionIndex) {
    VirtualMachine.instructionIndex = instructionIndex;
  }
}
