package adventofcode2025;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;

public class Day4 {

    public static void main(String[] args) throws IOException {
        // TODO Auto-generated method stub
        ArrayList<String> list = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader("input/day4/input.txt"));
        String line = "";
        while ((line = reader.readLine()) != null) {
            list.add(line);
        }
        reader.close();
        Day4 day = new Day4();
        
        long start = System.currentTimeMillis();
        System.out.println("Part 1: " + day.run(list, true));
        System.out.println("Time: " + (System.currentTimeMillis() - start) / 1000d);
        
        start = System.currentTimeMillis();
        System.out.println("Part 2: " + day.run(list, false));
        System.out.println("Time: " + (System.currentTimeMillis() - start) / 1000d);
    }
    
    private int run(ArrayList<String> list, boolean part1) {
        int res = 0;
        Queue<Integer> queue = new LinkedList<Integer>();
        HashSet<Integer> hash = new HashSet<Integer>();
        HashSet<Integer> hashHelper = new HashSet<Integer>();
        int width = list.get(0).length();
        for (int a = 0; a < width * width; a++) {
            int x = a % width;
            int y = a / width;
            if (list.get(y).charAt(x) == '@') {
                queue.add(a);
                hash.add(a);
            }
        }
        int len = queue.size();
        int prevRes = 0;
        while (len > 0) {
            int pos = queue.remove();
            int x = pos % width;
            int y = pos / width;
            int count = 0;
            for (int[] dir : new int[][] {{1,0}, {1,1}, {0,1}, {-1,1} ,{-1,0} ,{-1,-1} ,{0,-1} , {1,-1}}) {
                int nx = x + dir[0];
                int ny = y + dir[1];
                if (nx >= 0 && nx < width && ny >= 0 && ny < width) {
                    count += hash.contains(ny * width + nx) ? 1 : 0;
                }
            } 
            if (count < 4) {
                hashHelper.add(pos);
                res++;
            } else {
                queue.add(pos);
            }
            len--;
            if (!part1 && len == 0 && prevRes != res) {
                prevRes = res;
                len = queue.size();
                for (int tmp : hashHelper) {
                    hash.remove(tmp);
                }
            }
        }
        return res;
    }
}
