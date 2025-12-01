/*
question name - car wash
question link - https://codeforces.com/gym/105943/problem/1 */
import java.util.*;
public class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int fixed = sc.nextInt();
        int payPerMin = sc.nextInt();
        int payPerLitre = sc.nextInt();

        int minPerWash = sc.nextInt();
        int volWater = sc.nextInt();

        int amountPerMin = payPerMin * minPerWash;
        int amountPerLitre = payPerLitre * volWater;

        int res = Math.min(fixed,Math.min(amountPerMin,amountPerLitre));
        System.out.println(res);
    }
}