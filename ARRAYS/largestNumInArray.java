// public class largestNumInArray {
//     public static int getLargest(int numbers[]) {
//         int max = numbers[0];
//         for(int i=0; i<numbers.length; i++) {
//             if(numbers[i] > max) {
//                 max = numbers[i];
//             }
//         }
//         return max;
//     }
//     public static void main(String[] args) {
//         int numbers[] = {2, 4, 6, 8, 10, 30, 14, 16};

//         int largest = getLargest(numbers);
//         System.out.println("the largest number is : " + largest);
//     }
// }

//2nd method
public class largestNumInArray {

    public static int getLargest(int numbers[]) {
        int largest = Integer.MIN_VALUE; // -infinity
        int smallest = Integer.MAX_VALUE; // +infinity

        for(int i=0; i<numbers.length; i++) {
            if(largest < numbers[i]) {
                largest = numbers[i];
            }
            if(smallest > numbers[i]) {
                smallest = numbers[i];
            }
        }
        System.out.println("smallest value is : " + smallest);
        return largest;
    }

    public static void main(String[] args) {
        int numbers[] = {2, 4, 55, 8, 10, 30, 14, 16};
        System.out.println("largest value is : " + getLargest(numbers));
    }
}