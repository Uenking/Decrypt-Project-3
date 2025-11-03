/**
 * Caesar cipher program. Reads an input text file and writes either an encrypted or decrypted
 * version to an output file using a Caesar shift.
 * 
 * @author Thomas Uenking
 * 
 */
import java.util.Scanner;
import java.io.PrintWriter;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Files;

public class Cipher {

    /** Minimum allowed Caesar shift (inclusive). */
    private static final int SHIFT_MIN = 1;
    /** Maximum allowed Caesar shift (inclusive). */
    private static final int SHIFT_MAX = 25;
    /** Number of letters in the English alphabet. */
    private static final int ALPHA_LEN = 26;
    /** Code point for uppercase 'A', used as base for A-Z. */
    private static final char UPPER_A = 'A';
    /** Code point for lowercase 'a', used as base for a-z. */
    private static final char LOWER_A = 'a';
    /** Exact usage text required by the spec. */
    private static final String USAGE = "Usage: java -cp bin Cipher {-e|-d} {1-25} infile outfile";

    /**
     * Command line: {-e|-d} {1-25} infile outfile
     * @param args
     */
    public static void main(String[] args) {
        if (args.length != 4) {
            printUsage();
            return;
        }

        String mode = args[0];
        if (!"-e".equals(mode) && !"-d".equals(mode)) {
            printUsage();
            return;
        }

        int shift;
        try {
            shift = Integer.parseInt(args[1]);
        } catch (NumberFormatException nfe) {
            printUsage();
            return;
        }
        if (shift < SHIFT_MIN || shift > SHIFT_MAX) {
            printUsage();
            return;
        }

        String inFile = args[2];
        Path inPath = Path.of(inFile);
        if (!(Files.exists(inPath) && Files.isReadable(inPath))) {
            System.out.println("Unable to access input file: " + inFile);
            return;
        }

        String outFile = args[3];
        Path outPath = Path.of(outFile);
        Scanner keyboard = new Scanner(System.in);
        if (Files.exists(outPath)) {
            System.out.print(outFile + " exists - OK to overwrite (y,n)?: ");
            String ans = keyboard.hasNextLine() ? keyboard.nextLine() : "";
            if (ans.isEmpty() || (!ans.startsWith("y") && !ans.startsWith("Y"))) {
                return;
            }
        }

        Scanner inputScanner = null;
        PrintWriter outputWriter = null;


        try {
            inputScanner = new Scanner(inPath);
        } catch (IOException ioe) {
            System.out.println("Unable to access input file: " + inFile);
            return;
        }


        try {
            outputWriter = new PrintWriter(outFile);
        } catch (FileNotFoundException fnfe) {
            System.out.println("Cannot create output file");
            if (inputScanner != null) {
                inputScanner.close();
            }
            return;
        }

        boolean encrypt = "-e".equals(mode);
        try {
            processFile(encrypt, shift, inputScanner, outputWriter);
        } finally {
            if (outputWriter != null) {
                outputWriter.close();
            }
            if (inputScanner != null) {
                inputScanner.close();
            }
        }
    }

    /** Prints the required usage message. */
    private static void printUsage() {
        System.out.println(USAGE);
    }

    /**
     * Processes the input file and writes transformed lines to the output file.
     *
     * @param encrypt        true to encrypt, false to decrypt
     * @param numberOfPlaces shift amount in the range 1-25
     * @param input          scanner for the input file
     * @param output         writer for the output file
     *
     * @throws IllegalArgumentException "Null input" if {@code input} is null
     * @throws IllegalArgumentException "Null output" if {@code output} is null
     * @throws IllegalArgumentException "Invalid places" if {@code numberOfPlaces}
     *                                  is not in 1-25
     */
    public static void processFile(boolean encrypt, int numberOfPlaces, Scanner input, PrintWriter output) {
        if (input == null) {
            throw new IllegalArgumentException("Null input");
        }
        if (output == null) {
            throw new IllegalArgumentException("Null output");
        }
        if (numberOfPlaces < SHIFT_MIN || numberOfPlaces > SHIFT_MAX) {
            throw new IllegalArgumentException("Invalid places");
        }

        while (input.hasNextLine()) {
            String line = input.nextLine();
            String processed = encrypt ? encryptLine(line, numberOfPlaces)
                                       : decryptLine(line, numberOfPlaces);
            output.print(processed + "\n");
        }
    }

    /**
     * Returns a copy of {@code line} with letters shifted forward.
     * Case is preserved; non-letters are unchanged.
     *
     * @param line            text to transform
     * @param numberOfPlaces  shift amount in the range 1-25
     * @return encrypted text
     *
     * @throws IllegalArgumentException "Null Line" if {@code line} is null
     * @throws IllegalArgumentException "Invalid places" if {@code numberOfPlaces}
     *                                  is not in 1-25
     */
    public static String encryptLine(String line, int numberOfPlaces) {
        if (line == null) {
            throw new IllegalArgumentException("Null line");
        }
        if (numberOfPlaces < SHIFT_MIN || numberOfPlaces > SHIFT_MAX) {
            throw new IllegalArgumentException("Invalid places");
        }

        String result = "";
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            result += shiftChar(c, numberOfPlaces);
        }
        return result;
    }

    /**
     * Returns a copy of {@code line} with letters shifted backward.
     *
     * @param line            text to transform
     * @param numberOfPlaces  shift amount in the range 1-25
     * @return decrypted text
     *
     * @throws IllegalArgumentException "Null Line" if {@code line} is null
     * @throws IllegalArgumentException "Invalid places" if {@code numberOfPlaces}
     *                                  is not in 1-25
     */
    public static String decryptLine(String line, int numberOfPlaces) {
        if (line == null) {
            throw new IllegalArgumentException("Null line");
        }
        if (numberOfPlaces < SHIFT_MIN || numberOfPlaces > SHIFT_MAX) {
            throw new IllegalArgumentException("Invalid places");
        }

        String result = "";
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            result += shiftChar(c, -numberOfPlaces);
        }
        return result;
    }

    /**
     * Shifts a single alphabetic character by {@code shift} positions.
     * Preserves case and wraps within A-Z or a-z. Non-letters are returned as-is.
     */
    private static char shiftChar(char c, int shift) {
        if (c >= UPPER_A && c <= 'Z') {
            int off = c - UPPER_A;
            int newOff = ((off + shift) % ALPHA_LEN + ALPHA_LEN) % ALPHA_LEN;
            return (char) (UPPER_A + newOff);
        } else if (c >= LOWER_A && c <= 'z') {
            int off = c - LOWER_A;
            int newOff = ((off + shift) % ALPHA_LEN + ALPHA_LEN) % ALPHA_LEN;
            return (char) (LOWER_A + newOff);
        } else {
            return c;
        }
    }
}
