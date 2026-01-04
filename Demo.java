import java.util.*;

public class Demo
{
    public static void main(String[] args)
    {
       
       Scanner guess=new Scanner(System.in);
       int number = (int)(Math.random()*100);
       int user;
       do{
            System.out.println("Enter your Guess Number(1-100)");
            user=guess.nextInt();
            if(user == number){
                System.out.println("Computer Choose " + number);
                System.out.println("You Choose " + user);
                System.out.println("You Win!");
            
            }
            else if(user < number){
                System.out.println("Please try higher Number");
            
            }
            else if(user > number){
                System.out.println("Please try lessser number");
            
            }
            else{
                System.out.println("Your out of counts");
            }
       }while(user>=0);
       

        
    }
}
