package IO;

import Processor.VirtualMachine;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class IoOperations {
  public static void matrixPrint(char[][] matrix) {
    clearConsole();

    for (int row = 0; row < matrix.length; row++) {
      for (int col = 0; col < matrix[row].length; col++) {
        System.out.print(matrix[row][col] + "\t");
      }

      System.out.println();
    }
  }

  public static void matrixPrint(String[][] matrix) {
    clearConsole();

    for (int row = 0; row < matrix.length; row++) {
      System.out.print("    ");
      for (int col = 0; col < matrix[row].length; col++) {
        System.out.print(matrix[row][col]);
      }
      System.out.println();
      }
  }

  public static String getInput(String prompt) {
    final Scanner scanner = new Scanner(System.in);

    System.out.println(prompt);

    return scanner.nextLine();
  }

  private static void clearConsole() {

    for (int i = 0; i < VirtualMachine.BOARD_SIZE*5; ++i) System.out.println();
  }

  public static ArrayList<String> readFile(String path) throws IOException {
    ArrayList<String> fileLines = new ArrayList<>();
    try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
      String line;
      while ((line = reader.readLine()) != null) {
        fileLines.add(line);
      }
    }

    return fileLines;
  }

  public static String normliseName(String string) {
    return string.toUpperCase().charAt(0) + string.toLowerCase().substring(1);
  }
}
