public class PlayAround {
    public static int x() {
        try { return 6; }
        finally { System.out.println("Finally"); }
}
}

public static void main(String[] args) {
    System.out.println(PlayAround.x());
}