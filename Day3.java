import java.util.*;
import java.io.*;
public class Day3 {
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
    public static void main(String[] args) {
        try {
            Scanner sc=new Scanner(new File("day3.txt"));
            long sum = 0;
            while (sc.hasNext()) {
                String s = sc.next();
                if (s.length()>0)
                sum+=Long.parseLong(maxString(s, 12));
            }
            System.out.println(sum);
        } catch (FileNotFoundException ex) {}
    }
}