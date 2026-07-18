import java.util.Scanner;

public class assg5
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        for(int i=a;i<=b;i++)
        {
            int n=i;
            int s=0;

            while(n>0)
            {
                int d=n%10;
                int f=1;

                for(int j=1;j<=d;j++)
                {
                    f=f*j;
                }

                s=s+f;
                n=n/10;
            }

            if(s==i)
            {
                System.out.println(i);
            }
        }
        sc.close();
    }
}