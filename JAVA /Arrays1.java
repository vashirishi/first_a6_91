public class Arrays1{
    public static void main(String[] args) {
        int[] months = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        for (int i = 0; i < months.length; i++) {
            System.out.println("Month " + (i + 1) + " has " + months[i] + " days.");
        }
    }
} 
