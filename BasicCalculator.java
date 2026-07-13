import java.util.*;
class BasicCalculator
{
    static Scanner sc=new Scanner(System.in);
    public static void add(){
        System.out.println("Enter your numbers: ");
        //System.out.println("Enter your numbers: ");
        long a=sc.nextLong();
        long b=sc.nextLong();
        System.out.println(a+b);
        
    }
    public static void sub(){
        System.out.println("Enter your numbers: ");
        long a=sc.nextLong();
        long b=sc.nextLong();
        System.out.println(a-b);
        
    }
    public static void mul(){
        System.out.println("Enter your numbers: ");
        long a=sc.nextLong();
        long b=sc.nextLong();
        System.out.println(a*b);
        
    }
    public static void div(){
        System.out.println("Enter your numbers: ");
        long a=sc.nextLong();
        long b=sc.nextLong();
        if(b==0)
        {
            System.out.println("Cant be divided with 0");
        }else{
        System.out.println(a/b);
        }
        
    } 
    public static void calci(){
        boolean start=true;
    while(start){
            System.out.println("Enter your choice: ");
            int op=sc.nextInt();
            switch (op) {
                case 1:
                    add();
                    break;
                case 2:
                    sub();
                    break;
                case 3:
                    mul();
                    break;
                case 4:
                    div();
                    break;
                case 5:
                    System.out.println("Thank you");
                    start=false;
                    break;
                default:
                    System.out.println("Please enter valid an option");
            }
        }
    }
    public static void main(String[] args)
    {
        boolean start=true;
        while(start){
            System.out.println("YOUR CALCULATOR");
            System.out.println("_____________________");
            System.out.println(" 1.ADDITION \n 2.SUBTRACTION \n 3.MULTIPLICATION \n 4.DIVISION \n 5.EXIT");
            //boolean start=true;
            calci();
                System.out.println("Do you want to continue (yes/no)");
                String res=sc.next();
                if(res.equalsIgnoreCase("yes") || res.equalsIgnoreCase("y") )
                {
                    start=true;
                    calci();
                }
                else
                {
                    System.out.println("Bye Bye!");
                    break;
                }
        }
    }
}