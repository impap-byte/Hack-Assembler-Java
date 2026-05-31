import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class Main {
	private static SymbolTable symTable;
	public static void firstPass(String fileName) {
		symTable = new SymbolTable();
		Parser parser = new Parser(fileName);
		int romAddress = 0;
		while(parser.hasMoreCommands()) {
			parser.advance();
			if (parser.getCurrentCommand().trim().equals("")) continue;
			// Save the newly encountered label "(Xxx)" 
			if (parser.commandType() == Parser.ComType.L_COMMAND) {
				symTable.addEntry(parser.symbol(), romAddress);
			}
			//Increase the ROM address
			else {
				romAddress++;
			}
		}
		parser.close();
	}
	public static void secondPass(String fileName) {
		int nextVariableAddress = 16;
		Parser parser = new Parser(fileName);
		List<String> machineCode = new ArrayList<>();
		try (PrintWriter writer = new PrintWriter(new FileWriter(fileName.substring(fileName.lastIndexOf("/") + 1, fileName.indexOf(".")) + ".hack"))){
			while(parser.hasMoreCommands()) {
		        parser.advance();
		        if (parser.getCurrentCommand().trim().equals("")) continue;
		        //System.out.println("Parsed: " + parser.getCurrentCommand());
		        //Check type
		        //System.out.println("Type:" + parser.commandType());
		        Parser.ComType commandType = parser.commandType();
		        if (commandType == Parser.ComType.A_COMMAND) {
		        	String symbol = parser.symbol();
		        	int value = 0;
		        	//System.out.println("symbol:" + symbol);
		        	//Check if it is number
		        	if(Character.isDigit(symbol.charAt(0))) { 
		        		value = Integer.parseInt(parser.symbol());
		        	}
		        	//Check if the symbol is known
		        	else if(symTable.containsKey(symbol)) {
		        		value = symTable.getAddress(symbol);
		        	}
		        	//Add new symbol
		        	else {
		        		symTable.addEntry(symbol, nextVariableAddress);
		        		value = nextVariableAddress;
		        		nextVariableAddress++;
		        	}
		        	//Put it in a 16 bit binary string form
		        	String binary = Integer.toBinaryString(value);
		        	//System.out.println("Binary:" + "0" + String.format("%15s", binary).replace(' ', '0'));
	        		machineCode.add("0" + String.format("%15s", binary).replace(' ', '0'));
		        }
		        else if (commandType == Parser.ComType.C_COMMAND) {
		        	//System.out.println("Comp part:" + parser.comp());
		        	//System.out.println("Dest part:" + parser.dest());
		        	//System.out.println("Jump part:" + parser.jump());
		        	//System.out.println("Binary:" + "111" + Code.comp(parser.comp()) + Code.dest(parser.dest()) + Code.jump(parser.jump()));
		        	machineCode.add("111" + Code.comp(parser.comp()) + Code.dest(parser.dest()) + Code.jump(parser.jump()));
		        }
		        
		        //System.out.println("*************************************");
		    }
			for (int i = 0; i < machineCode.size() - 1; i++) {
				writer.println(machineCode.get(i));
			}
			//Avoid newline character at the last line
			writer.print(machineCode.get(machineCode.size() - 1));
			System.out.println("Conversion successful!");
		} catch (IOException e) {
			e.printStackTrace();
		}
		parser.close();
	}
	public static void main(String[] args) {
	    if (args.length == 0) {
	        System.out.println("Usage: java Main <filename.asm>");
	        return; // Exit if no file is provided
	    }
	    
	    String inputFile = args[0];
	    
	    // Pass the inputFile
	    firstPass(inputFile);
	    secondPass(inputFile);
	}

}
