import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        int[] nums = {1, 1, 1, 2, 2, 3, 3, 3, 3};

        int length = removeDuplicates(nums);

        System.out.print("Результат: [");
        for (int i = 0; i < length; i++) {
            System.out.print(nums[i]);
            if (i < length - 1) System.out.print(", ");
        }
        System.out.println("]");
    }

    public static int removeDuplicates(int[] nums) {
        int write = 1;
        for (int read = 1; read < nums.length; read++) {
            if (nums[read] != nums[read - 1]) {
                nums[write] = nums[read];
                write++;
            }
        }
        return write;
    }
}