/*
Name- A. Shizuku Hoshikawa and Farm Legs
question link - https://codeforces.com/problemset/problem/2171/A */
import java.util.*;
public class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while(t!=0)
        {
            int n = sc.nextInt();
            if(n%2!=0)
                System.out.println(0);
            else
            {
                int res = Math.floorDiv(n, 4)+1;
                System.out.println(res);
            }


            t--;
        }
    }
}