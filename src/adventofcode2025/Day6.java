package adventofcode2025;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class Day6 {

    public static void main(String[] args) throws IOException {
        // TODO Auto-generated method stub
        ArrayList<String> list = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader("input/day6/input.txt"));
        String line = "";
        while ((line = reader.readLine()) != null) {
            list.add(line);
        }
        reader.close();
        Day6 day = new Day6();
        
        long start = System.currentTimeMillis();
        System.out.println("Part 1: " + day.part1(list));
        System.out.println("Time: " + (System.currentTimeMillis() - start) / 1000d);
        
        start = System.currentTimeMillis();
        System.out.println("Part 2: " + day.part2(list));
        System.out.println("Time: " + (System.currentTimeMillis() - start) / 1000d);
    }
    
    private long part1(ArrayList<String> list) {
        long res = 0;
        int size = list.size();
        ArrayList<String[]> arr = new ArrayList<>();
        for (int a = 0; a < size; a++) {
            //System.out.println(list.get(a).length());
            String[] parts = list.get(a).trim().split("\\s+");
            //System.out.println(parts.length);
            arr.add(parts);
        }
        
        for (int a = 0; a < arr.get(0).length; a++) {
            char op = arr.get(size - 1)[a].charAt(0);
            long tmp = op == '*' ? 1 : 0;
            for (int b = 0; b < size - 1; b++) {
                long n = Long.parseLong(arr.get(b)[a]);
                tmp = op == '*' ? n * tmp : n + tmp;
            }
            res += tmp;
        }
        
        return res;
    }
    
    private long part2(ArrayList<String> list) {
        long res = 0;
        int size = list.size();
        String[] opts = list.get(size - 1).trim().split("\\s+");
        int optIdx = opts.length - 1;
        long value = opts[optIdx].charAt(0) == '*' ? 1 : 0; 
        for (int a = list.get(0).length() - 1; a >= 0; a--) {
            long n = 0;
            boolean foundDigit = false;
            for (int b = 0; b < size - 1; b++) {
                char ch = list.get(b).charAt(a);
                long d = ch != ' ' ?  ch - '0' : 0;
                foundDigit = ch != ' ' ? true : foundDigit;
                n = ch != ' ' ? n * 10 + d : n;
            }
            if (foundDigit) {
                //System.out.println(n);
                value = opts[optIdx].charAt(0) == '*' ? value * n : value + n;
            } else {
                res += value;
                value = opts[--optIdx].charAt(0) == '*' ? 1 : 0; 
            }
        }
        
        return res + value;
    }
}
