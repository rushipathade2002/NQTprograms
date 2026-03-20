import java.util.*;

public class DuplicateArrayElemtRemove {

    public static int[] removeDuplicate(int arr[]) {
        int n = arr.length;
        int[] temp = new int[n];
        int index = 0;

        for (int i = 0; i < n; i++) {
            boolean isDuplicate = false;

            for (int j = 0; j < index; j++) {
                if (arr[i] == temp[j]) {
                    isDuplicate = true;
                    break;
                }
            }

            if (!isDuplicate) {
                temp[index++] = arr[i];
            }
        }

        return Arrays.copyOf(temp, index);
    }

    public static void main(String args[]) {
        int arr[] = {2, 4, 5, 1, 6, 2, 9, 5, 4, 7, 8, 3};

        int result[] = removeDuplicate(arr);
        System.out.println(Arrays.toString(result));
    }
}