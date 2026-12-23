// Harshad numbers between given numbers
//A Harshad number (also called a Niven number) is an integer that is evenly divisible by the sum of its digits.
// ex  18: (1 + 8 = 9), and (18 div 9 = 2) (Harshad)

import java.io.*;

class program448
{
    public static void main(String A[]) throws Exception
    {
        int iNo = 0;
        int iSum = 0;
        int iDigit = 0;
        int iTemp = 0;

        int iStart = 0, iEnd = 0, i = 0;
        
        BufferedReader bobj = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Enter starting point number : ");
        iStart = Integer.parseInt(bobj.readLine());

        System.out.println("Enter ending point number : ");
        iEnd = Integer.parseInt(bobj.readLine());

        System.out.println("Harshad numbers are :");

        for(i = iStart; i <= iEnd; i++)
        {
            iNo= i;

            while(iNo != 0)
            {
                iDigit = iNo % 10;
                iSum = iSum + iDigit;
                iNo = iNo / 10;
            }

            if(i % iSum == 0)
            {
                System.out.println(i);

            }
            
            iSum = 0;
        }
        
        
    }
      
}