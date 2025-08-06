import java.util.*;// this is the package for accessing the scanner class
class calculator
{
    public static void main(String args[])
    {
        // creating a scanner object
        Scanner s=new Scanner(System.in);
        System.out.println("************************** Hi User Welcome use this calculator***********************");
        System.out.println("+,-,*,/,%");
        System.out.println("Enter first number");
        int A=s.nextInt();
        System.out.println("Enter second number");
        int B=s.nextInt();
        System.out.println("Please enter your symbol");
        char a=s.next().charAt(0);
        int C;        
        switch(a)// select your choice by using switch case
        {
            case '+':
                // for addition
                 C=A+B;
                System.out.println("The sum of the numbers "+A+" and "+B+" is: "+C);
                break;
            case '-':
                // for substraction 
                 C=A-B;
               System.out.println("The substraction of the numbers "+A+" and "+B+" is: "+C);
                break;
            case '*':
               // for multipication
                C=A*B;
               System.out.println("The multipication of the numbers "+A+" and "+B+" is: "+C);
                break;
            case '/':
                // for division
                C=A/B;
                System.out.println("The division of the numbers "+A+" and "+B+" is: "+C);    
                break;
            case '%':
                // for knowing the remainders
                C=A%B;
                System.out.println("The remainder of the numbers "+A+" and "+B+" is: "+C);
                break;
            default:
                // if selected wrong choice then print the below statement
                System.out.println("OOPS!!!! you entered a wrong symbol");    


        }
    }
}