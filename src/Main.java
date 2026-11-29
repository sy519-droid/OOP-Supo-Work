import java.util.Arrays;
void changeList (int[] x) {
    x[0] += 1;
}

void reassign (int[] x) {
    int[] y = new int[]{0};
    x = y;
}
void main (String[] args) {
    int[] test = {1,2,3};
    System.out.println(Arrays.toString(test)); // Expect [1,2,3]
    changeList(test);
    System.out.println(Arrays.toString(test)); // Expect [2,2,3]
    reassign(test);
    System.out.println(Arrays.toString(test)); // Expect [2,2,3]
}
