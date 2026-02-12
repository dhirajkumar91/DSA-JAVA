//Print out the sum of the numbers in the second row of the “nums” array.

public class twoDArraySum {
    public static int sum(int nums[][]) {
        int sum = 0;
        int col = nums[0].length;

        for(int j=0; j<col; j++) {
            sum += nums[1][j];
        }
        return sum;
    }
    public static void main(String[] args) {
        int nums[][] = {{1, 4, 9},
                        {11, 4, 3},
                        {2, 2, 3},
                        };

        System.out.println("sum = " + sum(nums));
    }
}
