public class HalfLowerHalfUpper {
    public static void main(String[] args) {
        String str = "HelloWorld";
        char chars[] = str.toCharArray();
        int mid = chars.length / 2;

        for (int i = 0; i < chars.length; i++) {
            if (i < mid) {
                if (chars[i] >= 'A' && chars[i] <= 'Z') {
                    chars[i] = (char) (chars[i] + 32); // Convert to lowercase
                }
            } else {
                if (chars[i] >= 'a' && chars[i] <= 'z') {
                    chars[i] = (char) (chars[i] - 32); // Convert to uppercase
                }
            }
        }

        String result = new String(chars);
        System.out.println("Converted String: " + result);
    }
}