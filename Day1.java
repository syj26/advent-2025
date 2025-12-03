import java.util.*;
import java.io.*;
public class Day1 {
    public static int positiveMod(int a, int modulus) {
        if (a>=0) {
            return a%modulus;
        } else {
            return (a+(a/modulus)*(-modulus)+modulus)%modulus;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner("");
        try {
            sc=new Scanner(new File("day1.txt"));
        } catch (FileNotFoundException ex) {}
        int dial = 50;
        int count=0;
        while (sc.hasNext()) {
            String s = sc.next();
            char first = s.charAt(0);
            int move = Integer.parseInt(s.substring(1));
            if (first=='L') {
                int newDial=positiveMod(dial-move, 100);
                if (newDial>dial && dial>0 || newDial==0) {
                    count+=1+move/100;
                } else {
                    count+=move/100;
                }
                dial=newDial;
            } else if (first=='R') {
                int newDial=positiveMod(dial+move, 100);
                if (newDial<dial) {
                    count+=1+move/100;
                } else {
                    count+=move/100;
                }
                dial=newDial;
            } else {
                System.out.println("error");
            }
        }
        System.out.println(count);
    }
}