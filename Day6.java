import java.util.*;
import java.io.*;
public class Day6 {
    public static long digitSum(long n) {
        if (n<10) {
            return n;
        } else {
            return n%10+digitSum(n/10);
        }
    }
    public static long power (long a, int b) {
    if (b == 0)     return 1;
    if (b == 1)     return a;
    if (isEven(b))  return     power (a * a, b/2);     //even a=(a^2)^b/2
    else            return a * power (a * a, b/2);     //odd  a=a*(a^2)^b/2
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner("");
        long sum = 0;
        try {
            sc=new Scanner(new File("day6.txt"));
        } catch (FileNotFoundException ex) {}
        String line = sc.nextLine();
        Scanner ln = new Scanner(line);
        ArrayList<ArrayList<Long>> problems = new ArrayList<ArrayList<Long>>();
        int index = 0;
        while(ln.hasNext()) {
            problems.add(new ArrayList<Long>());
            problems.get(index).add(ln.nextLong());
            index++;
        }
        index = 0;
        while (sc.hasNextLine()) {
            line = sc.nextLine();
            ln = new Scanner(line);
            if (!line.contains("+") && !line.contains("*")) {
                while(ln.hasNext()) {
                    problems.get(index).add(ln.nextLong());
                    index++;
                }
                index = 0;
            } else {
                while (ln.hasNext()) {
                    ArrayList<Long> problem = problems.get(index);
                    String s = ln.next();
                    if (s.equals("+")) {
                        long ans = 0;
                        for (int j=0; j<problem.size(); j++) {
                            ans+=problem.get(j);
                        }
                        sum+=ans;
                    } else if (s.equals("*")) {
                        long ans = 1;
                        for (int j=0; j<problem.size(); j++) {
                            ans*=problem.get(j);
                        }
                        sum+=ans;
                    }
                    index++;
                }
                
            }
        }
        System.out.println(sum);
    }
}