import java.util.NoSuchElementException;

public class RetValTest {
    public static String sEmail = "";

    public static void extractCamEmail (String sentence) {
        if (sentence == null || sentence.length() == 0) {
            throw new IllegalArgumentException ("Empty email address, not accepted.");
        }
        String tokens[] = sentence.split(" ");
        for (int i = 0; i < tokens.length; i++) {
            if (tokens[i].endsWith("@cam.ac.uk")) {
                sEmail = tokens[i];
                System.out.println("Successfully extracted!");
                return;
            }
        }
        throw new NoSuchElementException ("No @cam.ac.uk email found");
    }

    public static void main(String[] args) {
        RetValTest.extractCamEmail("My email is rkh23@cam.ac.uk");
    }
}