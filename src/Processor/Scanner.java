package Processor;

import Exceptions.ParsserException;
import Exceptions.ScannerException;

import java.util.ArrayList;
import java.util.Arrays;

public class Scanner {
  private static boolean isValid(char current) {
    return Character.isDigit(current) || Character.isLetter(current);
  }

  public static String[][] tokenize(ArrayList<String> file) throws ScannerException {
    ArrayList<ArrayList<String>> lines = new ArrayList<>();
    int line=0;

    for (String currentLine : file){
      String[] toknes= currentLine == null ? new String[0] : currentLine.trim().split("\\s+");
      ArrayList<String> lineValidToknes = new ArrayList<>();

      for(String token : toknes){
        for (char current :token.toCharArray()){
          if(!isValid(current)){
            throw new ScannerException(line,current);
          }
        }

        lineValidToknes.add(token);
      }

      lines.add(lineValidToknes);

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
