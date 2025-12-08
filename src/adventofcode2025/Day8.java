package adventofcode2025;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;

public class Day8 {

    public static void main(String[] args) throws IOException {
        // TODO Auto-generated method stub
        ArrayList<String> list = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader("input/day8/input.txt"));
        String line = "";
        while ((line = reader.readLine()) != null) {
            list.add(line);
        }
        reader.close();
        Day8 day = new Day8();
        
        long start = System.currentTimeMillis();
        System.out.println("Part 1: " + day.run(list, 1000, true));
        System.out.println("Time: " + (System.currentTimeMillis() - start) / 1000d);
        
        start = System.currentTimeMillis();
        System.out.println("Part 2: " + day.run(list, 1000, false));
        System.out.println("Time: " + (System.currentTimeMillis() - start) / 1000d);
    }
    
    private long run(ArrayList<String> list, int len, boolean part1) {

        ArrayList<Circuit> arr = new ArrayList<>();
        for (int a = 0; a < list.size(); a++) {
            for (int b = a + 1; b < list.size(); b++) {
                String[] posA = list.get(a).split(",");
                String[] posB = list.get(b).split(",");
                
                arr.add(new Circuit(
                    new Pos(posA[0], posA[1], posA[2]),
                    new Pos(posB[0], posB[1], posB[2])
                ));
            
            }
        }
        
        Collections.sort(arr, (a, b) -> { return a.dist < b.dist ? -1 : (a.dist > b.dist ? 1 : 0); });
        
        ArrayList<HashSet<Long>> circuits = new ArrayList<>();
        HashSet<Long> inACircuit = new HashSet<>();
        HashMap<Long, HashSet<Long>> map = new HashMap<>();
        int conn = 0;
        for (Circuit cir : arr) {
            //System.out.println(cir);
            long hashA = cir.a.hash();
            long hashB = cir.b.hash();
            conn++;
            if (!inACircuit.contains(hashA) && !inACircuit.contains(hashB)) {
                inACircuit.add(hashA);
                inACircuit.add(hashB);
                HashSet<Long> newHash = new HashSet<>();
                newHash.add(hashA);
                newHash.add(hashB);
                map.put(hashA, newHash);
                map.put(hashB, newHash);
                circuits.add(newHash);
            } else if (inACircuit.contains(hashA) && !inACircuit.contains(hashB)) {
                inACircuit.add(hashB);
                map.get(hashA).add(hashB);
                map.put(hashB, map.get(hashA));
            } else if (!inACircuit.contains(hashA) && inACircuit.contains(hashB)) {
                inACircuit.add(hashA);
                map.get(hashB).add(hashA);
                map.put(hashA, map.get(hashB));
            } else {
                HashSet<Long> hashsetA = map.get(hashA);
                HashSet<Long> hashsetB = map.get(hashB);
                if (!hashsetA.equals(hashsetB)) {
                    for (long hash : hashsetB) {
                        hashsetA.add(hash);
                        map.put(hash, hashsetA);
                    }
                    circuits.remove(hashsetB);
                }
            }
            
            if (!part1 && circuits.size() == 1 && circuits.get(0).size() == list.size()) {
                return cir.a.x * cir.b.x;
            }
            
            if (part1 && conn == len) {
                break;
            }
        }
        
        ArrayList<Integer> sizes = new ArrayList<>();
        for (HashSet<Long> hash : circuits) {
            sizes.add(hash.size());
        }
        Collections.sort(sizes, Collections.reverseOrder());        
        return sizes.get(0) * sizes.get(1) * sizes.get(2);
    }
    
    class Circuit {
        Pos a, b;
        long dist;
        Circuit(Pos a, Pos b) {
            this.a = a;
            this.b = b;
            dist = (a.x - b.x) * (a.x - b.x) + (a.y - b.y) * (a.y - b.y) + (a.z - b.z) * (a.z - b.z);
        }
        
        public String toString() {
            return a + " " + b + "    " + dist;
        }
    }
    
    class Pos {
        long x, y, z;
        Pos(String x, String y, String z) {
            this.x = Integer.parseInt(x);
            this.y = Integer.parseInt(y);
            this.z = Integer.parseInt(z);
        }
        public String toString() {
            return this.x + "," + this.y + "," + this.z + " hash:" + hash();
        }
        public long hash() {
            return x * 1000000000000l + y * 1000000 + z;
        }
    }
}
