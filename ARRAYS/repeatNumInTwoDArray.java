public class repeatNumInTwoDArray {
    public static int checkRepetition(int arr[][], int key) {
        //int row = arr.length, col = arr[0].length;
        int count = 0;
        for(int i=0; i<arr.length; i++) {
            
            for(int j=0; j<arr[0].length; j++) {
                if(arr[i][j] == key) {
                    count++;
                }
            }
        }
        return count;
    }
    public static void main(String[] args) {
        int arr[][] = {{4, 7, 8}, {8, 8, 7}};

        System.out.println(checkRepetition(arr, 7));
    }
}
