import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Day1 {
    public static int part1() {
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
    
        //Use a priority queue sorted by value, keeping the top 3 IDs (if a new one is higher, the queue is reordered and the 4th is removed)
        PriorityQueue<Map.Entry<Integer, Integer>> topIds = new PriorityQueue<>(Entry.comparingByValue());

        for (Map.Entry<Integer, Integer> id : idCount.entrySet()) {
            topIds.offer(id);
            if (topIds.size() > 3) topIds.poll();
        }
        System.out.println("Most frequent IDs: " + topIds);
        int solution = 1;
        
        //product of IDs returned ^_^
        for (Map.Entry<Integer, Integer> entry : topIds) solution *= entry.getKey();
        return solution;
    }

    public static void main(String[] args) {
        System.out.print(part1());
    }
}