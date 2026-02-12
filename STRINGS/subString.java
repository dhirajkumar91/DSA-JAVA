public class subString {

    public static String sub_String(String str, int si, int ei) {
        String substr = "";
        for(int i=si; i<ei; i++) {
            substr += str.charAt(i);
        }
        return substr;
    }
    public static void main(String[] args) {
        String str = "HelloWorld";
        System.out.println(sub_String(str, 0, 5));

        System.out.println(str.substring(0, 5)); //It is by-default function if java to find the substring
    }
}
