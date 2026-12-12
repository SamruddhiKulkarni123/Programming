// Harshad number
//A Harshad number (also called a Niven number) is an integer that is evenly divisible by the sum of its digits.
// ex  18: (1 + 8 = 9), and (18 div 9 = 2) (Harshad)

import java.io.*;

class program447
{
    public static void main(String A[]) throws Exception
    {
        int iNo = 0;
        int iSum = 0;
        int iDigit = 0;
        int iTemp = 0;
        
        BufferedReader bobj = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Enter number : ");
        iNo = Integer.parseInt(bobj.readLine());

        iTemp = iNo;

        while(iNo != 0)
        {
            iDigit = iNo % 10;
            iSum = iSum + iDigit;
            iNo = iNo / 10;
        }

        if(iTemp % iSum == 0)
        {
            System.out.println("It is harshad number");

        }
        else
        {
            System.out.println("It is not harshad number");
        }

        
        
    }
      
}