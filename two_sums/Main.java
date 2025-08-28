import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        int[] nums = {1, 2, 5, 6, 7, 8};

        Scanner input = new Scanner(System.in);
        System.out.print("Целевая сумма: ");
        int sum = input.nextInt();

        input.close();
        System.out.println();

        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            int currentSum = nums[left] + nums[right];
            if (currentSum == sum) {
                System.out.println("Числа, дающие в сумме " + sum + ": " + nums[left] + " и " + nums[right]);
                return;
            } else if (currentSum < sum) {
                left++;
            } else {
                right--;
            }
        }

        System.out.println("Нет двух чисел, дающих в сумме " + sum);

    }
}