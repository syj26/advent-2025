import java.util.*;
import java.io.*;
public class Day5 {
    public static String maxString(String s, int length) {
        if (length==0) {
            return "";
        } else {
            char maxChar = s.charAt(0);
            int maxCharIndex=0;
            for (int i=0; i<s.length()-length+1; i++) {
                if (s.charAt(i)>maxChar) {
                    maxChar = s.charAt(i);
                    maxCharIndex = i;
                }
            }
            return maxChar+maxString(s.substring(maxCharIndex+1), length-1);
        }
        
    }
    public static boolean safe(long[][] goodRanges, long food) {
        for (int i=0; i<goodRanges.length; i++) {
            if (food>=goodRanges[i][0] && food<=goodRanges[i][1]) {
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner("");
        int count = 0;
        try {
            sc=new Scanner(new File("day5.txt"));
        } catch (FileNotFoundException ex) {}
        ArrayList<String[]> ranges = new ArrayList<String[]>();
        ArrayList<String> foods = new ArrayList<String>();
        boolean range = true;
        while (sc.hasNext()) {
            String s = sc.nextLine();
            if (s.contains("-")) {
                ranges.add(s.split("-"));
            } else if (s.length()>0){
                foods.add(s);
            }
        }
        long[][] goodRanges = new long[ranges.size()][2];
        long[] checkFoods = new long[foods.size()];
        for (int i=0; i<goodRanges.length; i++) {
            goodRanges[i]=new long[]{Long.parseLong(ranges.get(i)[0]), Long.parseLong(ranges.get(i)[1])};
        }
        for (int i=0; i<checkFoods.length; i++) {
            checkFoods[i]=Long.parseLong(foods.get(i));
        }
        for (int i=0; i<checkFoods.length; i++) {
            if (safe(goodRanges, checkFoods[i])) {
                count++;
            }
        }
        System.out.println(count);
    }
}