import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ReadFile {
    public static void main(String[] args) {
        File file = new File("number.txt");
        List<Pair> pairs = new ArrayList<>();

        try (Scanner myReader = new Scanner(file)) { 
            while (myReader.hasNextLine()) { // Read all pairs inside the hashset
                String data = myReader.nextLine();
                String[] parts = data.split(",");
                int first = Integer.parseInt(parts[0].trim());
                int second = Integer.parseInt(parts[1].trim());
                Pair tuple = new Pair(first, second);
                pairs.add(tuple);
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found");
            e.printStackTrace();
        }
        Collections.sort(pairs, (s1, s2) -> {
            int fc = Integer.compare(s1.getFirst(), s2.getFirst());
            if (fc == 0) {return Integer.compare(s1.getSecond(), s2.getSecond());}
            else {return fc;}
            });
        for (Pair pair: pairs) {
            System.out.println(pair);
        }
    }
}