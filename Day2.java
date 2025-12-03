import java.util.*;
import java.io.*;
public class Day2 {
    public static boolean checkRepeating(long n) {
        double log = Math.log10(n);
        for (int i=2; i<=(int)log+1; i++) {
            if (checkRepeating(n, i)) {
                return true;
            }
        }
        return false;
    }
    public static boolean checkRepeating(long n, int period) {
        long preserve = n;
        double log = Math.log10(n);
        if (((int)log)%period != period-1) {
            return false;
        }
        int digits = ((int)log)/period+1;
        long powOfTen = (int) Math.pow(10, digits);
        if (powOfTen%10==9) {
            powOfTen++;
        }
        long repeated = n%powOfTen;
        while (n>0) {
            if (n%powOfTen!=repeated) {
                return false;
            }
            n=n/powOfTen;
        }
        System.out.println(preserve+", "+repeated+", "+period);
        return true;
    }
    public static void main(String[] args) {
        long sum = 0;
        String input = "194-253,81430782-81451118,7709443-7841298,28377-38007,6841236050-6841305978,2222204551-2222236166,2623-4197,318169-385942,9827-16119,580816-616131,646982-683917,147-181,90-120,3545483464-3545590623,4304-5747,246071-314284,8484833630-8484865127,743942-795868,42-53,1435-2086,50480-60875,16232012-16441905,94275676-94433683,61509567-61686956,3872051-4002614,6918792899-6918944930,77312-106847,282-387,829099-1016957,288251787-288311732,6271381-6313272,9877430-10095488,59-87,161112-224439,851833788-851871307,6638265-6688423,434-624,1-20,26-40,6700-9791,990-1307,73673424-73819233";
        String[] broken = input.split(",");
        long[] starts, ends;
        starts = new long[broken.length];
        ends = new long[broken.length];
        for (int i=0; i<starts.length; i++) {
            starts[i]=Long.parseLong(broken[i].split("-")[0]);
        }
        for (int i=0; i<ends.length; i++) {
            ends[i]=Long.parseLong(broken[i].split("-")[1]);
        }
        for (int i=0; i<broken.length; i++) {
            for (long j=starts[i]; j<=ends[i]; j++) {
                if (checkRepeating(j)) {
                    sum+=j;
                }
            }
        }
        System.out.println(sum);
    }
}