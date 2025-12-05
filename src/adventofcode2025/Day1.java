package adventofcode2025;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class Day1 {

    public static void main(String[] args) throws IOException {
        // TODO Auto-generated method stub
        ArrayList<String> list = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader("input/day1/input.txt"));
        String line = "";
        while ((line = reader.readLine()) != null) {
            list.add(line);
        }
        reader.close();
        Day1 day = new Day1();
        System.out.println("Part 1: " + day.part1(list));
        System.out.println("Part 2: " + day.part2(list));
    }
    
    private int part1(ArrayList<String> list) {
        int res = 0;
        int num = 50;
        for (String line : list) {
            char dir = line.charAt(0);
            int tmp = Integer.parseInt(line.substring(1));
            num += tmp * (dir == 'L' ? -1 : 1);
            num = (num % 100 + 100) % 100;
            res += num == 0 ? 1 : 0;
        }
        return res;
    }
    
    private int part2(ArrayList<String> list) {
        // 6358
        int res = 0;
        int num = 50;
        for (String line : list) {
            char dir = line.charAt(0);
            int tmp = Integer.parseInt(line.substring(1));
            int prev = num;
            num += tmp * (dir == 'L' ? -1 : 1);
            if (num >= 100) {
                res += num / 100;
            } else if (num <= 0) {
                if (prev > 0) {
                    res += (num * -1 + 100) / 100;
                } else {
                    res += num * -1 / 100;
                }
            }
            num = (num % 100 + 100) % 100;
        }
        return res;
    }
}
