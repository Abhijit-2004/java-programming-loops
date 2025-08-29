
/*WHILE LOOP*/

/*

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("enter the number of times you want to print hello world :");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int counter = 1;
        while (counter<=n)
        {
            System.out.println("hello world");
           counter ++ ;
        }
    }
}


 */

// print numbers 1 to 10
/*
public  class Main {
    public static void main(String[] args) {
        int counter = 1;
        while (counter<=10)
        {
            System.out.println(counter);
            counter++;
        }
    }
}



 */

//PRINT NUMBER 1 TO N

/*
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("enter your value");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int counter = 1;
        while (counter<= n)
        {
            System.out.println(counter);
            counter++;
        }
    }
}


 */

//print sum of first n natural numbers
/*
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("enter your value");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int counter = 1;
        int sum = 0;
        while (counter<= n)
        {

            sum = counter + sum;
            counter++;
        }
        System.out.println( "sum of the  terms is"  +sum);
    }
}


 */


//for loop
/*
public class Main {
    public static void main(String[] args) {
        for (int i = 1 ; i<=5 ; i++)
        {
            System.out.println("hello world");

        }
    }
}

 */

//print "*" pattern

import java.util.Scanner;

/*
public class Main {
    public static void main(String[] args) {
        for (int line =1 ; line<=4 ; line++)
        {
            System.out.println("****");
        }
    }
}


 */
//REVERSE THE GIVEN NUMBER

/*
public class Main {
    public static void main(String[] args) {
        System.out.println("enter the number");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        while(n>0)
        {
            int lastDigit = n % 10;
            System.out.print(  + lastDigit +" ");
             n = n/10;
        }

    }
}


 */
//DO WHILE LOOP
/*
public class Main {
    public static void main(String[] args) {
        int counter = 1;
        do {
            System.out.println("hello world");
            counter++;
        }while (counter<=5);
    }
}


 */
//BREAK STATEMENT
/*
public class Main {
    public static void main(String[] args) {
        for (int i =1 ; i<=5 ; i++)
        {

            if (i==3)
            {
                break;
            }
            System.out.println(i);
        }
    }
}

 */

//keep entering the numbers till the multile of 10

public class Main {
    public static void main(String[] args) {
        System.out.println("enter your number");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        while (n>0){
          if (n%10==0){
              System.out.println("it is multiple of 10");
          }
        }
    }
}




































