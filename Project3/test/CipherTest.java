import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

/**
 * Program to test Cipher methods
 * @author Suzanne Balik
 * @author Michelle Glatz
 * @author Thomas Uenking
 */
public class CipherTest {

    /** Example */
    public static final String EXAMPLE = "A is for apple and Z is for zephyr.";
 
    /** Encrypted Example */
    public static final String EXAMPLE_SHIFT_5 = "F nx ktw fuuqj fsi E nx ktw ejumdw.";
 
    /** Alphabet */
    public static final String ALPHABET = "abcdefghijklmnopqrstuvwxyz";
    
    
    /** Alphabet Shifted 3 */
    public static final String ALPHABET_SHIFT_3 = "defghijklmnopqrstuvwxyzabc";
    
/** Tests encryptLine on the example sentence with a shift of 5. */
    @Test
    public void testEncryptLineExampleShift5() {
        String description = "Shift example 5";
        String actual = Cipher.encryptLine(EXAMPLE, 5);
        assertEquals(EXAMPLE_SHIFT_5, actual, description);
    }
    
/** Tests encryptLine on the lowercase alphabet with a shift of 3. */
    @Test
    public void testEncryptLineAlphabetShift3() {
        String description = "Shift example 3";
        String actual = Cipher.encryptLine(ALPHABET, 3);
        assertEquals(ALPHABET_SHIFT_3, actual, description);
    } 

/** Tests decryptLine on the example sentence with a shift of 5. */
    @Test
    public void testDecryptLineExampleShift5() {
        String description = "Decrypt example shift 5";
        String actual = Cipher.decryptLine(EXAMPLE_SHIFT_5, 5);
        assertEquals(EXAMPLE, actual, description);
    }
    
/** Tests decryptLine on the lowercase alphabet with a shift of 3. */
    @Test
    public void testDecryptLineAlphabetShift3() {
        String description = "Decrypt example shift 3";
        String actual = Cipher.decryptLine(ALPHABET_SHIFT_3, 3);
        assertEquals(ALPHABET, actual, description);
    } 

    /** Tests encryptLine with input that contains no letters (only digits/punct). */
    @Test
    public void testEncryptLineNoLetters() {
        String input = "123 45!?; 0-_=+";
        String description = "Encrypt with no letters should be unchanged";
        String actual = Cipher.encryptLine(input, 10);
        assertEquals(input, actual, description);
    }

    /** Tests decryptLine with input that contains no letters (only digits/punct). */
    @Test
    public void testDecryptLineNoLetters() {
        String input = "123 45!?; 0-_=+";
        String description = "Decrypt with no letters should be unchanged";
        String actual = Cipher.decryptLine(input, 10);
        assertEquals(input, actual, description);
    }

    /** Tests encryptLine with a shift of 25 (equivalent to shifting back by 1). */
    @Test
    public void testEncryptLineShift25() {
        String description = "Encrypt alphabet with shift 25";
        String expected = "zabcdefghijklmnopqrstuvwxy";
        String actual = Cipher.encryptLine(ALPHABET, 25);
        assertEquals(expected, actual, description);
    }

    /** Tests decryptLine with a shift of 25 (equivalent to shifting forward by 1). */
    @Test
    public void testDecryptLineShift25() {
        String description = "Decrypt alphabet with shift 25";
        String encrypted = "zabcdefghijklmnopqrstuvwxy";
        String actual = Cipher.decryptLine(encrypted, 25);
        assertEquals(ALPHABET, actual, description);
    }
    /**
     * Test the Cipher methods with invalid values
     */
/** Verifies required IllegalArgumentException cases and messages. */
    @Test
    public void testInvalidMethods() throws FileNotFoundException {

        // Invalid test cases are provided for you below - You do NOT
        // need to add additional invalid tests. Just make sure these
        // pass!

        /* test methods with null inputs and insure tested first */
        Exception exception = assertThrows(IllegalArgumentException.class,
            () -> Cipher.encryptLine(null, 0),
                                 "Cipher.encryptLine(null, 0)");
        assertEquals("Null line", exception.getMessage(),
                     "Testing Cipher.encryptLine(null, 0) - " +
                     "Null line exception message");
                     
        exception = assertThrows(IllegalArgumentException.class,
            () -> Cipher.decryptLine(null, 3),
                                 "Cipher.decryptLine(null, 0)");
        assertEquals("Null line", exception.getMessage(),
                     "Testing Cipher.decryptLine(null, 0) - " +
                     "Null line exception message");

        exception = assertThrows(IllegalArgumentException.class,
            () -> Cipher.processFile(true, 0, null, null),
                                 "Cipher.processFile(true, 0, null, null)");
        assertEquals("Null input", exception.getMessage(),
                     "Testing Cipher.processFile(true, 0, null, null) - " +
                     "Null input exception message");
        
        Scanner input = new Scanner(EXAMPLE);
        exception = assertThrows(IllegalArgumentException.class,
            () -> Cipher.processFile(true, 0, input, null),
                                 "Cipher.processFile(true, 0, input, null)");
        assertEquals("Null output", exception.getMessage(),
                     "Testing Cipher.processFile(true, 0, input, null) - " +
                     "Null output exception message");
     

        /* test methods with invalid number of places */                     
        exception = assertThrows(IllegalArgumentException.class,
            () -> Cipher.encryptLine(EXAMPLE, 0),
                                 "Cipher.encryptLine(EXAMPLE, 0)");
        assertEquals("Invalid places", exception.getMessage(),
                     "Testing Cipher.encryptLine(EXAMPLE, 0) - " +
                     "Invalid places exception message");
                     
        exception = assertThrows(IllegalArgumentException.class,
            () -> Cipher.encryptLine(EXAMPLE, 26),
                                 "Cipher.encryptLine(EXAMPLE, 26)");
        assertEquals("Invalid places", exception.getMessage(),
                     "Testing Cipher.encryptLine(EXAMPLE, 26) - " +
                     "Invalid places exception message");                     
                     
        exception = assertThrows(IllegalArgumentException.class,
            () -> Cipher.decryptLine(EXAMPLE, 0),
                                 "Cipher.decryptLine(EXAMPLE, 0)");
        assertEquals("Invalid places", exception.getMessage(),
                     "Testing Cipher.decryptLine(EXAMPLE, 0) - " +
                     "Invalid places exception message");
                     
        exception = assertThrows(IllegalArgumentException.class,
            () -> Cipher.decryptLine(EXAMPLE, 26),
                                 "Cipher.decryptLine(EXAMPLE, 26)");
        assertEquals("Invalid places", exception.getMessage(),
                     "Testing Cipher.decryptLine(EXAMPLE, 26) - " +
                     "Invalid places exception message"); 
        
        PrintWriter output = new PrintWriter(new FileOutputStream(EXAMPLE_SHIFT_5));
        exception = assertThrows(IllegalArgumentException.class,
            () -> Cipher.processFile(true, 0, input, output),
                                 "Cipher.processFile(true, 0, input, output)");
        assertEquals("Invalid places", exception.getMessage(),
                     "Testing Cipher.processFile(true, 0, input, output) - " +
                     "Invalid places exception message");
                     
        exception = assertThrows(IllegalArgumentException.class,
            () -> Cipher.processFile(false, 26, input, output),
                                 "Cipher.processFile(false, 26, input, output)");
        assertEquals("Invalid places", exception.getMessage(),
                     "Testing Cipher.processFile(false, 26, input, output) - " +
                     "Invalid places exception message");                     
                    
    } 
    
/** Integration tests for processFile: encrypt/decrypt files and compare. */
    @Test
    public void testProcessFile() throws FileNotFoundException {

        // You do NOT need to add additional processFile tests. Just make sure these
        // pass!
        Scanner input = new Scanner(new FileInputStream("test-files/RoadNotTaken.txt"));
        
        String expected = "test-files/exp_EncryptedRoadNotTaken.txt";
        String actual = "test-files/encryptedRoadNotTaken.txt"; 
        // Delete file if it already exists
        Path path = Path.of(actual);
        try {
            Files.deleteIfExists(path);
        } catch (IOException e) {
            // Nothing needs to be done
            e.printStackTrace();
        }
  
        PrintWriter output = new PrintWriter(new FileOutputStream(actual));
        Cipher.processFile(true, 10, input, output);       
        output.close();
        assertFilesEqual(expected, actual, 
                         "encrypted_example.txt should match exp_encrypted_example.txt");
                         
        input = new Scanner(EXAMPLE_SHIFT_5);
        
        expected = "test-files/example.txt";
        actual = "test-files/decrypted_example.txt"; 
        // Delete file if it already exists
        path = Path.of(actual);
        try {
            Files.deleteIfExists(path);
        } catch (IOException e) {
            // Nothing needs to be done
            e.printStackTrace();
        }
  
        output = new PrintWriter(new FileOutputStream(actual));
        Cipher.processFile(false, 5, input, output);       
        output.close();
        assertFilesEqual(expected, actual, 
                         "decrypted_example.txt should match example.txt");
                        

    }    
    
    /**
     * Tests whether files contain the same contents
     * 
     * @param pathToExpected path to file with expected contents
     * @param pathToActual path to file with actual content
     * @param message message for test
     * @throws FileNotFoundException if Scanner cannot be constructed with file
     */
    private void assertFilesEqual(String pathToExpected, String pathToActual, String message)
            throws FileNotFoundException {
        try (Scanner expected = new Scanner(new FileInputStream(pathToExpected));
                Scanner actual = new Scanner(new FileInputStream(pathToActual));) {
            while (expected.hasNextLine()) {
                if (!actual.hasNextLine()) { // checks that actual has line as well
                    fail(message + ": Actual missing line(s)");
                } else { // both have another line
                    assertEquals(expected.nextLine(), actual.nextLine(),
                            message + ": Checking line equality");
                }
            }

            if (actual.hasNextLine()) {
                fail(message + ": Actual has extra line(s)");
            }
        } 
    }   
}