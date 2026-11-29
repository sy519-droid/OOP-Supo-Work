import java.util.Comparator;

public class CarComparator implements Comparator<Car> {
    @Override
    public int compare(Car c1, Car c2) {
        int m1 = c1.getManufacturer().compareTo(c2.getManufacturer());
        if (m1 == 0) {
            return Integer.compare(c1.getAge(), c2.getAge());
        }
        else {return m1;}
    }
}