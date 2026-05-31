
public class Code {
	public static String dest(String mnemonic) {	
		String firstBit = (mnemonic.contains("A") ? "1" : "0");
		String secondBit = (mnemonic.contains("D") ? "1" : "0");
		String thirdBit = (mnemonic.contains("M") ? "1" : "0");
		return firstBit + secondBit + thirdBit;
	}
	public static String comp(String mnemonic) {
		String aBit = "0";
		String remainingBits = "000000";
		if (mnemonic.contains("M")) {
	        aBit = "1";
	        mnemonic = mnemonic.replace("M", "A");
	    }
		switch(mnemonic) {
			case "0":
				remainingBits = "101010";
				break;
			case "1":
				remainingBits = "111111";
				break;
			case "-1":
				remainingBits = "111010";
				break;
			case "D":
				remainingBits = "001100";
				break;
			case "A":
				remainingBits = "110000";
				break;
			case "!D":
				remainingBits = "001101";
				break;
			case "!A":
				remainingBits = "110001";
				break;
			case "-D":
				remainingBits = "001111";
				break;
			case "-A":
				remainingBits = "110011";
				break;
			case "D+1":
				remainingBits = "011111";
				break;
			case "A+1":
				remainingBits = "110111";
				break;
			case "D-1":
				remainingBits = "001110";
				break;
			case "A-1":
				remainingBits = "110010";
				break;
			case "D+A":
				remainingBits = "000010";
				break;
			case "D-A":
				remainingBits = "010011";
				break;
			case "A-D":
				remainingBits = "000111";
				break;
			case "D&A":
				remainingBits = "000000";
				break;
			case "D|A":
				remainingBits = "010101";
				break;
			default:
				throw new IllegalArgumentException("Unknown command: " + mnemonic);
				
		}
		return aBit + remainingBits;
	}
	public static String jump(String mnemonic) {
		if(mnemonic.equals("")) {
			return "000";
		}
		switch(mnemonic) {
			case "JGT":
				return "001";
			case "JEQ":
				return "010";
			case "JGE":
				return "011";
			case "JLT":
				return "100";
			case "JNE":
				return "101";
			case "JLE":
				return "110";
			case "JMP":
				return "111";
			default:
				throw new IllegalArgumentException("Unknown jump condition: " + mnemonic);
		}
	}
}
