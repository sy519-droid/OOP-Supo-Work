public record Point3D(int x, int y, int z) implements Comparable<Point3D> {
    @Override
    public int compareTo(Point3D other) {
        int zc = Integer.compare(z, other.z);
        if (zc != 0) {
            return zc;
        }
        else {
            int yc = Integer.compare(y, other.y);
            if (yc != 0) {
                return yc;
            }
            return Integer.compare(x, other.x);
        }
    }
}

void main(String[] args) {
    Point3D p1 = new Point3D(1, 2, 3);
    Point3D p2 = new Point3D(1, 2, 4);
    Point3D p3 = new Point3D(-1, -2, 10);
    System.out.println(p1.compareTo(p2)); // Output: -1
    System.out.println(p2.compareTo(p3)); // Output: -1
}