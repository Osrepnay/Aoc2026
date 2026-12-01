import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Day01Part1 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner s = new Scanner(new File("inputs/input01"));
        Map<Integer, Integer> occ = new HashMap<>();
        while (s.hasNextInt()) {
            int x = s.nextInt();
            occ.merge(x, 1, Integer::sum);
        }
        var three = occ.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue())
                .toList()
                .reversed()
                .subList(0, 3)
                .stream()
                .map(Map.Entry::getKey)
                .reduce((a, b) -> a * b)
                .orElse(1);
        System.out.println(three);
    }
}
