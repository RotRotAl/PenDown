package IO;
public enum Color {
    //Color end string, color reset
    WHITE("\033[0m",0),
    BLACK("\033[0;30m",1),
    RED("\033[0;31m",2),
    GREEN("\033[0;32m",3),
    YELLOW("\033[0;34m",4),
    BLUE("\033[0;33m",4),
    MAGENTA("\033[0;35m",6),
    CYAN("\033[0;36m",7);
    private final String code;

    public int getIndex() {
        return index;
    }

    private final int index;

    Color(String code,int index) {
        this.code = code;
        this.index=index;
    }

    @Override
    public String toString() {
        return code;
    }
    }