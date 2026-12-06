package processor;

import exceptions.ScannerException;

import java.util.ArrayList;

public class Scanner {
  private static boolean isValid(char current) {
    return Character.isDigit(current) || Character.isLetter(current);
  }

  public static String[][] tokenize(ArrayList<String> file) throws ScannerException {
    ArrayList<ArrayList<String>> lines = new ArrayList<>();
    int line = 0;

    for (String currentLine : file) {
      if (currentLine == null || currentLine.isBlank()) {
        line++;
        continue;
      }

      String[] tokens = currentLine.trim().split("\\s+");
      ArrayList<String> lineValidTokens = new ArrayList<>();

      for (String token : tokens) {
        for (char current : token.toCharArray()) {
          if (!isValid(current)) {
            throw new ScannerException(line, current);
          }
        }

        lineValidTokens.add(token);
      }

      lines.add(lineValidTokens);
      line++;
    }

    return converter(lines);
  }

  private static String[][] converter(ArrayList<ArrayList<String>> lines) {
    String[][] result = new String[lines.size()][];

    int offset = 0;

    for (ArrayList<String> line : lines) {
      result[offset] = lines.get(offset++).toArray(new String[0]);
    }

    return result;
  }
}
