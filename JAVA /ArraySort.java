import java.util.*;
public class ArraySort{
   public static void main(String[] args) {
        int[] numbers = {5, 3, 8, 1, 2};
        sortArray(numbers);
        for (int number : numbers) {
            System.out.print(number + " ");
        }
    }

    public static void sortArray(int[] array) {
        for (int i = 0; i < array.length - 1; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if (array[i] > array[j]) {
                    int temp = array[i];
                    array[i] = array[j];
                    
                    array[j] = temp;
                }
            }
        }
    }
}