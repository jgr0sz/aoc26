import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Day1 {
    public static String day1() {
        File idList = new File("day1.txt");
        Map<Integer, Integer> idCount = new HashMap<>();

        //Iterate through file, add key/value to hashmap, iterating value based on times an ID is encountered
        try (Scanner s = new Scanner(idList)) {
            while (s.hasNextInt()) {
                Integer id = s.nextInt();
                if (idCount.get(id) == null) idCount.put(id, 1);
                else idCount.put(id, idCount.get(id)+1);
            }
        }
        catch (FileNotFoundException e) {
            System.err.println(e);
        }
    
        int solution1 = 1;
        int solution2 = 1;
        //Use priority queues sorted by value, keeping the top/bottom 3 IDs (if a new one is higher/lower, the queue is reordered and the 4th is removed)
        PriorityQueue<Map.Entry<Integer, Integer>> topIds = new PriorityQueue<>(Entry.comparingByValue());
        PriorityQueue<Map.Entry<Integer, Integer>> bottomIds = new PriorityQueue<>(Map.Entry.<Integer, Integer>comparingByValue().reversed());

        for (Map.Entry<Integer, Integer> id : idCount.entrySet()) {
            topIds.offer(id);
            if (topIds.size() > 3) topIds.poll();

            bottomIds.offer(id);
            if (bottomIds.size() > 3) bottomIds.poll();
        }
    
        //products of IDs returned ^_^
        for (Map.Entry<Integer, Integer> entry : topIds) solution1 *= entry.getKey();
        for (Map.Entry<Integer, Integer> entry : bottomIds) solution2 *= entry.getKey();
        return String.format("Part 1: %s\nPart 2: %s\n", solution1, solution2);
    }

    public static void main(String[] args) {
        System.out.print(day1());
    }
}