import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;
import java.util.*;
import java.util.stream.Collectors;

/*
 * date:2025-08-14，AviaGames2
 **/

public class AviaGames2 {
    public static void main(String[] args) {
        if (args.length == 0) {
            return;
        }
        String filePath = args[0];
        Map<String, Integer> map = new HashMap<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String word = line.trim();
                if (!word.isEmpty()) {
                    map.put(word, map.getOrDefault(word, 0) + 1);
                }
            }
        } catch (Exception e) {
            return;
        }
        List<Map.Entry<String, Integer>> topEntries = map.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .limit(10).collect(Collectors.toList());
        System.out.println("出现次数最多的10个单词:");
        for (Map.Entry<String, Integer> entry : topEntries) {
            System.out.println(entry.getKey() + ":" + entry.getValue());
        }
    }
}

