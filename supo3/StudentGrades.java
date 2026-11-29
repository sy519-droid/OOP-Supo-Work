import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.TreeMap;
public class StudentGrades {
    private final TreeMap<String, Double> namesAndMarks = new TreeMap<>();

    public List<String> getStudentList() {
        if (namesAndMarks.isEmpty()) {
            throw new NullPointerException ("No student inside the list.");
        }
        else {
            return new ArrayList<>(namesAndMarks.keySet());
        }
    }

    public void addRecord(String name, double score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException ("Invalid score, must be between 0 and 100");
        }
        else {
            namesAndMarks.put(name, score);
        }
    }

    public List<String> topStudents (double percent) {
        List<String> names = this.getStudentList();
        Collections.sort(names, (s1, s2) -> Double.compare(namesAndMarks.get(s2), namesAndMarks.get(s1))); // Sort the names based on the mark
        int endIndex = (int) Math.ceil(names.size() * percent / 100); // the last student to return.
        return names.subList(0, endIndex);
    }

    public double medianMark() {
        List<Double> marks = new ArrayList<>(namesAndMarks.values());
        Collections.sort(marks);
        int size = marks.size();
        if (size % 2 == 0) { // get the average if there are even number of elements.
            return (marks.get(size / 2 - 1) + marks.get(size / 2)) / 2;
        }
        else {
            return marks.get(size / 2);
        }
    }
}