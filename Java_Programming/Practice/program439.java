// Strong number

//(A strong number (also called a Krishnamurthy number or factorion) 
// is a number where the sum of the factorials of its individual digits
//  equals the original number itself.)

import java.io.*;

class program439
{
    public static void main(String A[]) throws Exception
    {
        int iFact[] = {1,1,2,6,24,120,720,5040,40320,362880};           // Imp
        int iNo = 0;
        
        BufferedReader bobj = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Enter number : ");
        iNo = Integer.parseInt(bobj.readLine());

        int iTemp = 0;
        long iSum = 0;
        int iDigit = 0;

        iTemp = iNo;

        while(iNo != 0)
        {
            iDigit = iNo % 10;
            
            iSum = iSum + iFact[iDigit];

            iNo = iNo / 10;

            if(iSum > iTemp)
            {
                break;
            }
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