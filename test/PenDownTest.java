import exceptions.ParserException;
import exceptions.ScannerException;
import io.Color;
import instructions.Eof;
import instructions.Instruction;
import processor.Parser;
import processor.Scanner;
import processor.VirtualMachine;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;

public class PenDownTest {
  public static void main(String[] args) throws Exception {
    testScannerAndParserResilience();
    testParserErrors();
    testMovementAndDrawing();
    testSingleLoop();
    testNestedLoops();
    testRunStateReset();
    System.out.println("All PenDown tests passed.");
  }

  private static void testScannerAndParserResilience() throws Exception {
    String[][] tokens = Scanner.tokenize(
        new ArrayList<>(Arrays.asList("", " \t ", "  penup   ", null, "  eOF  ")));
    assert tokens.length == 2 : "blank and null lines should be skipped";
    assert Arrays.equals(tokens[0], new String[] {"penup"});
    assert Arrays.equals(tokens[1], new String[] {"eOF"});

    ArrayList<Instruction> instructions =
        Parser.parseTokens(Scanner.tokenize(lines("  pEnDoWn  ", "EoF")));
    assert instructions.size() == 2;
    assert instructions.get(1) instanceof Eof;

    ScannerException scannerException = expectThrows(
        ScannerException.class,
        () -> Scanner.tokenize(lines("  ", "forward 1!")));
    assert scannerException.getMessage().contains("line:1")
        : "blank lines must still count toward scanner line numbers";
  }

  private static void testParserErrors() throws Exception {
    assertParserError("notacommand", "EOF");
    assertParserError("forward", "EOF");
    assertParserError("forward 1 2", "EOF");
    assertParserError("jump 1", "EOF");
    assertParserError("setcolor orange", "EOF");
    assertParserError("forward 1");
    assertParserError("break", "EOF");
    assertParserError("loop 2", "EOF");
    assertParserError("loop 2", "loop 3", "break", "EOF");
  }

  private static void testMovementAndDrawing() throws Exception {
    runProgram(
        "setcolor red",
        "pendown",
        "forward 2",
        "backward 1",
        "right 2",
        "left 1",
        "penup",
        "forward 1",
        "pendown",
        "right 1",
        "jump 9 9",
        "forward 2",
        "penup",
        "eOF");

    String[][] expected = emptyBoard();
    String red = Color.RED.toString() + VirtualMachine.PAINT;
    expected[1][0] = red;
    expected[2][0] = red;
    expected[1][1] = red;
    expected[1][2] = red;
    expected[2][2] = red;

    assertBoardEquals(expected, VirtualMachine.board());
    assert VirtualMachine.pen().x() == 9 && VirtualMachine.pen().y() == 9
        : "jump and movement should leave the pen at the clamped boundary";
    assert VirtualMachine.isUp() : "penup should remain in effect after the last command";
    assert VirtualMachine.color().equals("RED");
  }

  private static void testSingleLoop() throws Exception {
    runProgram("loop 2", "forward 1", "break", "EOF");

    String[][] expected = emptyBoard();
    String black = Color.BLACK.toString() + VirtualMachine.PAINT;
    expected[1][0] = black;
    expected[2][0] = black;
    assertBoardEquals(expected, VirtualMachine.board());
  }

  private static void testNestedLoops() throws Exception {
    runProgram(
        "loop 2",
        "forward 1",
        "loop 2",
        "right 1",
        "break",
        "break",
        "EoF");

    String[][] expected = emptyBoard();
    String black = Color.BLACK.toString() + VirtualMachine.PAINT;
    expected[1][0] = black;
    expected[1][1] = black;
    expected[1][2] = black;
    expected[2][2] = black;
    expected[2][3] = black;
    expected[2][4] = black;
    assertBoardEquals(expected, VirtualMachine.board());
  }

  private static void testRunStateReset() throws Exception {
    runProgram("forward 1", "eof");

    String[][] expected = emptyBoard();
    expected[1][0] = Color.BLACK.toString() + VirtualMachine.PAINT;
    assertBoardEquals(expected, VirtualMachine.board());
    assert VirtualMachine.pen().x() == 1 && VirtualMachine.pen().y() == 0;
    assert !VirtualMachine.isUp() : "each run should start with the pen down";
    assert VirtualMachine.color().equals("BLACK") : "each run should restore the default color";
    assert VirtualMachine.instructionIndex() == 1
        : "the instruction pointer should not carry over from the previous run";
  }

  private static void assertParserError(String... source) throws Exception {
    expectThrows(
        ParserException.class,
        () -> Parser.parseTokens(Scanner.tokenize(lines(source))));
  }

  private static void runProgram(String... source) throws Exception {
    Path program = Files.createTempFile("pendown-test-", ".txt");
    PrintStream originalOut = System.out;
    try {
      Files.write(program, Arrays.asList(source));
      System.setOut(new PrintStream(new ByteArrayOutputStream()));
      VirtualMachine.run(program.toString());
    } finally {
      System.setOut(originalOut);
      Files.deleteIfExists(program);
    }
  }

  private static ArrayList<String> lines(String... source) {
    return new ArrayList<>(Arrays.asList(source));
  }

  private static String[][] emptyBoard() {
    String[][] board = new String[VirtualMachine.BOARD_SIZE][VirtualMachine.BOARD_SIZE];
    for (String[] row : board) {
      Arrays.fill(row, " ");
    }
    return board;
  }

  private static void assertBoardEquals(String[][] expected, String[][] actual) {
    assert expected.length == actual.length;
    for (int row = 0; row < expected.length; row++) {
      assert Arrays.equals(expected[row], actual[row])
          : "unexpected board contents at row " + row + ": " + Arrays.toString(actual[row]);
    }
  }

  private static <T extends Exception> T expectThrows(
      Class<T> expectedType, ThrowingRunnable action) throws Exception {
    try {
      action.run();
    } catch (Exception exception) {
      assert expectedType.isInstance(exception)
          : "expected " + expectedType.getSimpleName() + " but got " + exception;
      return expectedType.cast(exception);
    }
    throw new AssertionError("expected " + expectedType.getSimpleName());
  }

  @FunctionalInterface
  private interface ThrowingRunnable {
    void run() throws Exception;
  }
}
