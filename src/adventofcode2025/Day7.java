package adventofcode2025;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

public class Day7 {

    public static void main(String[] args) throws IOException {
        // TODO Auto-generated method stub
        ArrayList<String> list = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader("input/day7/input.txt"));
        String line = "";
        while ((line = reader.readLine()) != null) {
            list.add(line);
        }
        reader.close();
        Day7 day = new Day7();
        
        long start = System.currentTimeMillis();
        System.out.println("Part 1: " + day.run(list, true));
        System.out.println("Time: " + (System.currentTimeMillis() - start) / 1000d);
        
        start = System.currentTimeMillis();
        System.out.println("Part 2: " + day.run(list, false));
        System.out.println("Time: " + (System.currentTimeMillis() - start) / 1000d);
    }
    
    private long run(ArrayList<String> list, boolean part1) {
        int pos = 0;
        int height = list.size();
        int width = list.get(0).length();
        mem = new long[width * height];
        Arrays.fill(mem, -1);
        for (int a = 0; a < width * height; a++) {
            pos = list.get(a / width).charAt(a % width) == 'S' ? a : pos;
        }
        return dfs(pos, list, width, height, part1) + (part1 ? 0 : 1);
    }
    long[] mem;
    private long dfs(int pos, ArrayList<String>map, int width, int height, boolean part1) {
        if (pos / width >= height || pos % width >= width || pos % width < 0) {
            return 0;
        }
        if (mem[pos] >= 0) {
            return part1 ? 0: mem[pos];
        }
        int x = pos % width;
        int y = pos / width;
        char ch = map.get(y).charAt(x);
        long res = 0;
        y++;
        if (ch == 'S' || ch == '.') {
            res += dfs(y * width + x, map, width, height, part1);
        } else {
            res += 1 + dfs(y * width + x + 1, map, width, height, part1) + dfs(y * width + x - 1, map, width, height, part1);
        }
        mem[pos] = res;
        return res;
    }
}
