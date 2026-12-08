package practice.io;

public class CsvFormatException extends Exception{

    private  int line;
    public CsvFormatException(String msg, int line, Throwable cause){
        super(msg,cause);
        this.line =line;
    }

    public int getLine() {
        return line;
    }
}
