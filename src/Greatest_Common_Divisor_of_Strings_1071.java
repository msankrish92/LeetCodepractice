public class Greatest_Common_Divisor_of_Strings_1071 {

    public static String gcdOfStrings(String str1, String str2) {
        int i = 0;
        int j = 0;
        String largestString = "";
        while (i < str1.length()) {

            if (largestString.length() > 0 && i + largestString.length() <= str1.length()
                    && largestString.equals(str1.substring(i, i + largestString.length()))) {
                break;
            } else {
                largestString = largestString + str1.charAt(i);
                i++;
            }

        }
        while (i < str1.length()) {
            if (largestString.equals(str1.substring(i, largestString.length() + i))) {
                i = largestString.length() + i;
            } else {
                return "";
            }
        }
        while (j < str2.length()) {
            if (largestString.equals(str2.substring(j, largestString.length() + j))) {
                j = largestString.length() + j;
            } else {
                return "";
            }
        }
        return largestString;
    }

    public static void main(String[] args) {
        System.out.println(gcdOfStrings("ABCABC", "ABC"));
        System.out.println(gcdOfStrings("ABABAB", "ABAB"));
        System.out.println(gcdOfStrings("LEET", "CODE"));
    }
}
