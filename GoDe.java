public class GoDe {
    public static void main(String[] args) {
        String input = "AXXXXYYCT";
        String res = func(input);
        System.out.println(res);
    }

    // 高德-2025.9.2--字符串压缩
    public static String func(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        int count = 1;
        char currentChar = str.charAt(0);
        for (int i = 1; i < str.length(); i++) {
            if (str.charAt(i) == currentChar) {
                count++;
            } else {
                sb.append(count).append(currentChar);
                currentChar = str.charAt(i);
                count = 1;
            }
        }
        sb.append(count).append(currentChar);
        return sb.toString();
    }
}
