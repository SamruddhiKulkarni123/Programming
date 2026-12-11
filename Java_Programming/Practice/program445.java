// Armstrong number

//An Armstrong number is an integer equal to the sum of 
// its own digits, each raised to the power of the total number of digits.
//For example, 153 has 3 digits and \(1^3 + 5^3 + 3^3 = 1 + 125 + 27 = 153\), so it is an Armstrong number. 

import java.io.*;

class program445
{
    public static void main(String A[]) throws Exception
    {
        int iNo = 0;
        int iCount = 0;
        int iTemp = 0;

        BufferedReader bobj = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Enter number : ");
        iNo = Integer.parseInt(bobj.readLine());

        iTemp = iNo;

        while(iNo != 0)
        {
            iCount++;
            iNo = iNo / 10;
        }

        iNo = iTemp;
        int iDigit = 0;
        int iSum = 0;

        // 153 = 3^3 + 5^3 + 1^3
        while(iNo != 0)
        {
            iDigit = iNo % 10;

            iSum = iSum + (int)Math.pow(iDigit, iCount);

            iNo = iNo / 10;
        }

        if(iSum == iTemp)
        {
            System.out.println("In is armstrong number");
        }
        else
        {
            System.out.println("In is not armstrong number");
        }

        
    }
      
}