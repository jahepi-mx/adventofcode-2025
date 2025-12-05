package adventofcode2025;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

public class Day3 {

    public static void main(String[] args) throws IOException {
        // TODO Auto-generated method stub
        ArrayList<String> list = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader("input/day3/input.txt"));
        String line = "";
        while ((line = reader.readLine()) != null) {
            list.add(line);
        }
        reader.close();
        Day3 day = new Day3();
        
        long start = System.currentTimeMillis();
        System.out.println("Part 1: " + day.run(list, 2));
        System.out.println("Time: " + (System.currentTimeMillis() - start) / 1000d);
        
        start = System.currentTimeMillis();
        System.out.println("Part 2: " + day.run(list, 12));
        System.out.println("Time: " + (System.currentTimeMillis() - start) / 1000d);
    }
    
    private long run(ArrayList<String> list, int len) {
        long res = 0;
        for (String str : list) {
            mem = new long[str.length()][12];
            for (long[] tmp : mem) {
                Arrays.fill(tmp, -1);
            }
            res += max(str.toCharArray(), 0, 0, len) / 10;
        }
        return res;
    }
    
    long[][] mem;
    private long max(char[] arr, int index, int bits, int len) {
        if (index >= arr.length || bits >= len) {
            return 0;
        }
        if (mem[index][bits] != -1) {
            return mem[index][bits];
        }
        String a = (arr[index] - '0') + String.valueOf(max(arr, index + 1, bits + 1, len));
        String b = String.valueOf(max(arr, index + 1, bits, len));
        long max = Math.max(Long.valueOf(a), Long.valueOf(b));
        mem[index][bits] = max;
        return max;
    }
}
