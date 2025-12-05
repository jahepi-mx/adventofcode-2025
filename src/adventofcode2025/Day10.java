package adventofcode2025;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class Day10 {

    public static void main(String[] args) throws IOException {
        // TODO Auto-generated method stub
        ArrayList<String> list = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader("input/day10/input.txt"));
        String line = "";
        while ((line = reader.readLine()) != null) {
            list.add(line);
        }
        reader.close();
        Day10 day = new Day10();
        
        long start = System.currentTimeMillis();
        System.out.println("Part 1: " + day.part1(list));
        System.out.println("Time: " + (System.currentTimeMillis() - start) / 1000d);
        
        start = System.currentTimeMillis();
        System.out.println("Part 2: " + day.part2(list));
        System.out.println("Time: " + (System.currentTimeMillis() - start) / 1000d);
    }
    
    private int part1(ArrayList<String> list) {
        int res = 0;
        return res;
    }
    
    private int part2(ArrayList<String> list) {
        int res = 0;
        return res;
    }
}
