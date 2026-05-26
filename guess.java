import java.util.Random;
import java.util.Scanner;
public class guess
{
	public static void main(String[] args)
	{
		Random rand=new Random();
		Scanner sc=new Scanner(System.in);
		int randomNum=rand.nextInt(100)+1;
		int guess;
		System.out.println("=====Number guessing Game=====");
		System.out.println("Guess a number between 1 and 100");
		while(true)
		{
			System.out.println("Enter the guess:" );
			guess=sc.nextInt();
			if(guess>randomNum)
			{
				System.out.println("Too high");
			}
			else if(randomNum>guess)
			{
				System.out.println("Too Low");
			}
			else
			{
				System.out.println("Correct Guess!");
				break;
			}
		}
		sc.close();
	}
}

