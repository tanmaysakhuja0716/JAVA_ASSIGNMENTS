import java.util.Scanner;

public class assg4
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        int n = 27;

        for(int i=1;i<=5;i++)
        {
            int a = sc.nextInt();

            if(a==n)
            {
                System.out.println("Congratulations! You guessed it.");
                break;
            }
            else if(a<n)
            {
                System.out.println("Too Low");
            }
            else
            {
                System.out.println("Too High");
            }
        }

        System.out.println("Better Luck Next Time!");
        sc.close();


    }
}