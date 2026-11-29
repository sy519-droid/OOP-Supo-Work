public class Car implements Comparable<Car> {
    private String manufacturer;
    private int age;

    public String getManufacturer() {
        return this.manufacturer;
    }

    public int getAge() {
        return this.age;
    }

    @Override
    public int compareTo(Car other) {
        return this.manufacturer.compareTo(other.manufacturer);
    }
}
