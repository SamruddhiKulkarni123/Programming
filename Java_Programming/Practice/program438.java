// Strong number

//(A strong number (also called a Krishnamurthy number or factorion) 
// is a number where the sum of the factorials of its individual digits
//  equals the original number itself.)

import java.io.*;

class program438
{
    public static void main(String A[]) throws Exception
    {
        int iNo = 0;
        long iFact = 0;
        
        BufferedReader bobj = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Enter number : ");
        iNo = Integer.parseInt(bobj.readLine());

        iFact = 1;
        int iTemp = 0;
        long iSum = 0;
        int iDigit = 0;

        iTemp = iNo;

        while(iNo != 0)
        {
            iDigit = iNo % 10;

            while(iDigit != 0)
            {
                
                iFact = iFact * iDigit;
                iDigit--;

            }
            iSum = iSum + iFact;

            iNo = iNo / 10;

            iFact = 1;                  // Imp

        }

        if(iSum == iTemp)
        {
            System.out.println("It is Strong number");
        }
        else
        {
            System.out.println("It is not Strong number");
        }

        
    }
}