import java.util.Scanner;
import java.util.regex.Pattern;
import java.io.File;
import java.io.FileNotFoundException;

public class Parser {
	Scanner scan;
	String currentCommand;
	
	public enum ComType{
		A_COMMAND,
		C_COMMAND,
		L_COMMAND
	}
	
	public Parser(String fileName){
		try {
	        scan = new Scanner(new File(fileName));
	    } catch (FileNotFoundException e) {
	        System.out.println("File not found!");
	        System.exit(1);
	    }
	}
	public boolean hasMoreCommands() {
		return scan.hasNextLine();
	}
	public void advance() {
		String rawLine = scan.nextLine();
		rawLine = rawLine.replaceAll(" ", "");
		if(rawLine.contains("//")) {
			rawLine = rawLine.substring(0, rawLine.indexOf("//"));
		}
		currentCommand = rawLine;
	}
	public ComType commandType() {
		if(currentCommand.startsWith("@")){
			return ComType.A_COMMAND;
		}
		else if(currentCommand.contains("=") || currentCommand.contains(";")) {
			return ComType.C_COMMAND;
		}
		else {
			return ComType.L_COMMAND;
		}
	}
	public String symbol() {
		if(currentCommand.startsWith("(") && currentCommand.endsWith(")")) {
			return currentCommand.substring(1, currentCommand.length() - 1);
		}
		else if(currentCommand.startsWith("@")) {
			return currentCommand.substring(1);
		}
		return "";
	}
	public String dest() {
		String dest = (currentCommand.contains("=")) ? currentCommand.substring(0, currentCommand.indexOf("=")) : "";
		return dest;
	}
	public String comp() {
		int equalIndex = currentCommand.indexOf("=");
	    int semiIndex = currentCommand.indexOf(";");
	    int startIndex = (equalIndex == -1) ? 0 : equalIndex + 1;
	    int endIndex = (semiIndex == -1) ? currentCommand.length() : semiIndex;
		return currentCommand.substring(startIndex, endIndex);
	}
	public String jump() {
		String jump = (currentCommand.contains(";")) ? currentCommand.substring(currentCommand.indexOf(";") + 1) : "";
		return jump;
	}
	public String getCurrentCommand() {
		return currentCommand;
	}
	public void close() {
	    if (scan != null) {
	        scan.close();
	    }
	}
}
