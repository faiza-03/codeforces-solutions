// Problem: 2167A. Squares?
// Rating: 800
// Link: https://codeforces.com/problemset/problem/2167/A

import java.util.*;
public class Main 
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int q = sc.nextInt();

        while(q>0)
        {
            int n1 = sc.nextInt();
            int n2 = sc.nextInt();
            int n3 = sc.nextInt();
            int n4 = sc.nextInt();

            if(n1==n2 && n1==n3 && n1==n4)
                System.out.println("yes");
            else
                System.out.println("No");
        q--;
        }
    }
}