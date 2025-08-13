import java.util.Random;

/* date:2025-08-13，AviaGames
 * 1.springBoot中，过滤优先还是拦截优先？
 * 2.在Linux服务器中，查看内存与CPU的命令是什么？那个动态获取、那个可以将数据写入文件中？
 * 3.Linux中，查看进程的命令是什么？根据进程名称，找到这个进程的命令是什么？
 * 4.生单接口的测试用例设计？
 * 5.对springIOC与AOP的理解？
 **/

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
