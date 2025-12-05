package adventofcode2025;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;

public class Day5 {

    public static void main(String[] args) throws IOException {
        // TODO Auto-generated method stub
        ArrayList<String> list = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader("input/day5/input.txt"));
        String line = "";
        while ((line = reader.readLine()) != null) {
            list.add(line);
        }
        reader.close();
        Day5 day = new Day5();
        
        long start = System.currentTimeMillis();
        System.out.println("Part 1: " + day.part1(list));
        System.out.println("Time: " + (System.currentTimeMillis() - start) / 1000d);
        
        start = System.currentTimeMillis();
        System.out.println("Part 2: " + day.part2(list));
        System.out.println("Time: " + (System.currentTimeMillis() - start) / 1000d);
    }
    
    private int part1(ArrayList<String> list) {
        int res = 0;
        ArrayList<long[]> ranges = new ArrayList<>();
        ArrayList<Long> numbers = new ArrayList<>();
        for (String str : list) {
            if (str.indexOf('-') >= 0) {
                String[] range = str.split("-");
                long from = Long.valueOf(range[0]);
                long to = Long.valueOf(range[1]);
                ranges.add(new long[] {from, to});
            } else if (str.length() > 0) {
                numbers.add(Long.valueOf(str));
            }
        }
        for (long n : numbers) {
            for (long[] range : ranges) {
                if (n >= range[0] && n <= range[1]) {
                    res++;
                    break;
                }
            }
        }
        return res;
    }
    
    private long part2(ArrayList<String> list) {
        ArrayList<long[]> ranges = new ArrayList<>();
        for (String str : list) {
            if (str.indexOf('-') >= 0) {
                String[] range = str.split("-");
                long from = Long.valueOf(range[0]);
                long to = Long.valueOf(range[1]);
                ranges.add(new long[] {from, to});
            }
        }
        ranges.sort(Comparator
            .comparingLong((long[] a) -> a[0])
        );
        long res = 0;
        long currfrom = ranges.get(0)[0];
        long currto = ranges.get(0)[1];
        for (int a = 1; a < ranges.size(); a++) {
            long from = ranges.get(a)[0];
            long to = ranges.get(a)[1];
            if (currto < from) {
                res += currto - currfrom + 1;
                currto = to;
                currfrom = from;
            } else if (currto >= from && currto <= to) {
                currto = to;
            }
        }
        return res + currto - currfrom + 1;
    }
}
