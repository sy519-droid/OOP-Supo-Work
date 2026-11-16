
import java.util.Arrays;

public static int[][] transpose (int[][] matrix) {
    int n = matrix.length;
    for(int i = 0; i < n; i++){
        for(int j = 0; j < i; j++){
            int temp = matrix[i][j];
            matrix[i][j] = matrix[j][i];
            matrix[j][i] = temp;
        }
    }
    return matrix;
}

void main() {
    int[][] m = {{1,2,3},{4,5,6},{7,8,9}};
    System.out.println(Arrays.deepToString(transpose(m)));
}

public static int[][] idMatrix (int n) {
    int[][] matrix = new int[n][n]; // nxn matrix filled with 0
    for(int i = 0; i < n; i++){
        for(int j = 0; j < n; j++){
            if(i == j){
                matrix[i][j] = 1;
            }
        }
    }
    return matrix;
}

public static int lowestCommon (long a, long b) {
    String binaryA = Long.toBinaryString(a);
    String binaryB = Long.toBinaryString(b);
    char[] arrayA = binaryA.toCharArray();
    char[] arrayB = binaryB.toCharArray();
    int lenA = arrayA.length;
    int lenB = arrayB.length;
    int len = Math.min(lenA, lenB);
    int result = -1;
    for (int i = 0; i < len; i++) {
        if ((arrayA[lenA - 1 - i] == '1') &&
                (arrayB[lenB - 1 - i] == '1')) {
            result = i;
            break;
        }
    }
    return result;
}


