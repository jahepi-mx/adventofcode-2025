package adventofcode2025;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class Day2 {

    public static void main(String[] args) throws IOException {
        // TODO Auto-generated method stub
        ArrayList<String> list = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader("input/day2/input.txt"));
        String line = "";
        while ((line = reader.readLine()) != null) {
            list.add(line);
        }
        reader.close();
        Day2 day = new Day2();
        
        long start = System.currentTimeMillis();
        System.out.println("Part 1: " + day.part1(list));
        System.out.println("Time: " + (System.currentTimeMillis() - start) / 1000d);
        
        start = System.currentTimeMillis();
        System.out.println("Part 2: " + day.part2(list));
        System.out.println("Time: " + (System.currentTimeMillis() - start) / 1000d);
    }
    
    private long part1(ArrayList<String> list) {
        long res = 0;
        String[] ranges = list.get(0).split(",");
        for (String range : ranges) {
            String[] parts = range.split("-");
            long start = Long.parseLong(parts[0]);
            long end = Long.parseLong(parts[1]);
            for (long a = start; a <= end; a++) {
                int nDigits = (int) Math.ceil(Math.log10(a));
                long copy = a;
                long tmp = 0, pow = 1;
                if (nDigits % 2 == 0) {
                    for (int b = 0; b <  nDigits / 2; b++) {
                        tmp += copy % 10 * pow;
                        copy /= 10;
                        pow *= 10;
                    }
                    res += tmp * pow + tmp == a ? a : 0;
                }
            }
            
        }
        return res;
    }
    
    private long part2(ArrayList<String> list) {
        long res = 0;
        String[] ranges = list.get(0).split(",");
        for (String range : ranges) {
            String[] parts = range.split("-");
            long start = Long.parseLong(parts[0]);
            long end = Long.parseLong(parts[1]);
            for (long a = start; a <= end; a++) {
                int nDigits = (int) Math.ceil(Math.log10(a));
                long copy = a;
                long tmp = 0, pow = 1;
                out: for (int n = 1; n <= nDigits / 2; n++) {
                    tmp += copy % 10 * pow;
                    copy /= 10;
                    pow *= 10;
                    int pow2 = 1;
                    int mul = nDigits / n;
                    long tmp2 = 0;
                    for (int m = 0; m < mul; m++) {
                        tmp2 += pow2 * tmp;
                        pow2 *= pow;
                    }
                    if (tmp2 == a) {
                        res += a;
                        break out;
                    }
                }
            }
        }
        return res;
    }
}
