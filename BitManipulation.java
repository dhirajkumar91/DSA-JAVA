public class BitManipulation {
    public static void oddOrEven(int n) {
        int bitMask = 1; // bitMask --> wo number jiske sath ham AND operation perform karne waale hain
        if((n & bitMask) == 0) {
            //even number
            System.out.println("even number");
        } else {
            System.out.println("odd number");
        }
    }

    // Bit operations

    // Get Ith Bit
    public static int getIthBit(int n, int i) {
        int bitMask = 1<<i;
        if((n & bitMask) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    // Set Ith Bit
    public static int setIthBit(int n, int i) {
        int bitMask = 1<<i;
        return n | bitMask;
    }

    //Clear Ith Bit
    public static int clearIthBit(int n, int i) {
        int bitMask = ~(1<<i);
        return n & bitMask;
    }

    // Update Ith Bit
    public static int updateIthBit(int n, int i, int newBit) {
        // if(newBit == 0) {
        //     return clearIthBit(n, i);
        // } else {
        //     return setIthBit(n, i);
        // }

        // or in another way...
        n = clearIthBit(n, i);
        int bitMask = newBit<<i;
        return n | bitMask;
    }

    public static int clearIBits(int n, int i) {
        int bitMask = (~0)<<i;
        return n & bitMask;
    }

    // To clear range of bits
    public static int clearBitsInRange(int n, int i, int j) {
        int a = ((~0)<<(j+1));
        int b = (1<<i)-1;
        int bitMask = a | b;
        return n & bitMask;
    }

    // Check if a number is power of 2 or not.
    public static boolean isPowerOfTwo(int n) {
        return (n&(n-1)) == 0;
    }

    // Count set bits 
    public static int countSetBits(int n) {
        int count = 0;
        while (n > 0) {
            if ((n & 1) != 0) { // check our LSB
                count++;
            }
            n = n>>1;
        }

        return count;
    }

    // Fast Exponentiation
    public static int fastExpo(int a, int n) {
        int ans = 1;

        // n ko binary number mein convert karke uske bits ko analyze karenge
        while (n > 0) {
            // ham baar baar apne set bit ko check karenge, kya ham apne set bit tak pahunch gaye hain
            if ((n & 1) != 0) { //checking LSB, if it is giving nonZero value matlab wo hamari set bit hai, means LSB ki value 1 hai
                ans = ans * a; // jaise hi value 1 hai to waha par hamein power se multiply karna hai
            }
            // har step ke baad a ko update karna hai a^2
            a = a * a;
            n = n>>1; //ek-ek bit ko right ke taraf shift karenge, tab tak karte rahenge jab tak hamari n ki value 0 nahi ho jati
        }

        return ans;
    }
    public static void main(String[] args) {
        // oddOrEven(3);
        // oddOrEven(11);
        // oddOrEven(14);

        //System.out.println(getIthBit(10, 2));
        // System.out.println(setIthBit(10, 2));
        // System.out.println(clearIthBit(10, 1));
        // System.out.println(updateIthBit(10, 2, 1));
        // System.out.println(clearIBits(15, 2));
        // System.out.println(clearBitsInRange(10, 2, 4));
        // System.out.println(isPowerOfTwo(7));
        //System.out.println(countSetBits(15));
        System.out.println(fastExpo(3, 5));
    }
}