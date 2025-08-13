import java.util.Random;

/* date:2025-08-13 */

public class AviaGames {
    public static void main(String[] args) {
        System.out.println("小写字母：" + generateLowerCase(6));
        System.out.println("大写字母：" + generateUpperCase(6));
        System.out.println("数字组合：" + generateNumbers(6));
        System.out.println("数字字母：" + generateFromRange(8, 'A', 'F'));
    }

    public static String generateLowerCase(int length) {
        return generateFromRange(length, 'a', 'z');
    }

    public static String generateUpperCase(int length) {
        return generateFromRange(length, 'A', 'Z');
    }

    public static String generateNumbers(int length) {
        return generateFromRange(length, '0', '9');
    }

    public static String generateFromRange(int length, char start, char end) {
        Random random = new Random();
        return random.ints(start, end + 1)
                .limit(length)
                .collect(StringBuilder::new, StringBuilder::appendCodePoint,
                        StringBuilder::append).toString();
    }
}
