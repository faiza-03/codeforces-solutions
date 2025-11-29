// Problem: A. Ascii Art Contest
// Rating: 800
// Link: https://codeforces.com/problemset/problem/2172/A

import java.util.*;
public class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int g = sc.nextInt();
        int c = sc.nextInt();
        int l = sc.nextInt();
        int median;

        int max = Math.max(g,Math.max(c,l));
        int min = Math.min(g,Math.min(c,l));

        int diff = max - min;

        if(diff>=10)
            System.out.println("check again");
        else
        {
            median = g+c+l-min-max;
            System.out.println("final"+" "+ median);
        }
    }
}