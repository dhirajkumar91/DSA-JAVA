//Amazon
//compress "aaabbcccdd" --> "a3b2c3d2"

// public class stringCompression {

//     public static String compress(String str) {
//         String newStr = "";
//         //aaabc
//         for(int i=0; i<str.length(); i++) { // O(n)
//             Integer count = 1; //int is not used because int cannot be converted into string
//             while (i<str.length()-1 && str.charAt(i) == str.charAt(i+1)) {
//                 count++;
//                 i++;
//             }
//             newStr += str.charAt(i);
//             if (count > 1) {
//                 newStr += count.toString(); //converting count into string and appending it to string
//             }
//         }

//         return newStr;
//     }
//     public static void main(String[] args) {
//         String str = "aaabbcccdd";

//         System.out.println(compress(str));
//     }
// }


// Using StringBulider

public class stringCompression {
    public static String compress(String str) {
        StringBuilder sb = new StringBuilder("");
        //aaabbcccdd
        for(int i=0; i<str.length(); i++) {
            Integer count = 1;
            while(i<str.length()-1 && str.charAt(i) == str.charAt(i+1)) {
                count++;
                i++;
            }

            sb.append(str.charAt(i));

            if(count > 1) {
                sb.append(count.toString());
            }
        }
        return sb.toString();
    }
    public static void main(String[] args) {
        String str = "aaabbcccdd";

        System.out.println(compress(str));
    }
}