public class subArray {

    public static void printSubarrays (int numbers[]) {
        int ts = 0; //total subarrays
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;
        int sum = 0;
        for(int i=0; i<numbers.length; i++) {
            //int start = i; // no need
            for(int j=i; j<numbers.length; j++) {
                //int end = j; // no need
                sum = 0;
                currSum = 0;
                for(int k=i; k<=j; k++) { 
                    System.out.print(numbers[k]+" ");
                    currSum += numbers[k];
                    sum += currSum; //to calculate sum of all subarrays of any element
                } 
                ts++;
                System.out.println();
                System.out.println("sum of subarray = " + currSum);
                if(currSum > maxSum) {
                    maxSum = currSum;
                }
            }
            System.out.println("sum of all the subarrays of " + numbers[i] + " are " + sum); 
            System.out.println();
        }
        System.out.println("total number of subarrays = " + ts);
        System.out.println("max sum = " + maxSum);
    }
    public static void main(String[] args) {
        int numbers[] = {2, 4, 6, 8, 10};

        printSubarrays(numbers);
    }
}