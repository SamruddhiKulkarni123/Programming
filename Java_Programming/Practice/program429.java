// Generic 
// Matrix Operation

import java.util.*;

class Matrix <T extends Number>
{
    protected Number Arr[][];
    protected int iRow;
    protected int iCol;

    public Matrix(int iRow, int iCol)
    {
        Arr = new Number[iRow][iCol];

        System.out.println("Inside matrix constructor");

        this.iRow = iRow;
        this.iCol = iCol;

    }

    public void Accept()
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter the elements of matrix : ");

        for(int i = 0; i < iRow; i++)
        {
            for(int j = 0; j < iCol; j++)
            {
                Arr[i][j] = sobj.nextDouble();
            }

        }

    }

    public void Display()
    {
        System.out.println("Elements of the matrix are : ");

        for(int i = 0; i < iRow; i++)
        {
            for(int j = 0; j < iCol; j++)
            {
                System.out.print(Arr[i][j]+"\t");
            }
            System.out.println();

        }

    }

}

class MatrixLB<T extends Number> extends Matrix
{
    public MatrixLB(int iRow, int iCol)
    {
        super(iRow, iCol);

    }

    public double SummationAll()
    {
        double iSum = 0.0;
        int i = 0;
        int j = 0;

        for(i = 0; i < iRow; i++)
        {
            for(j = 0; j < iCol; j++)
            {
                iSum = iSum + Arr[i][j].doubleValue();
            }
        }

        return iSum;
    }

    public void SummationRow()
    {
        double iSum = 0.0;
        int i = 0;
        int j = 0;

        for(i = 0; i < iRow; i++)
        {
            for(j = 0; j < iCol; j++)
            {
                iSum = iSum + Arr[i][j].doubleValue();
            }

            System.out.println("Summation of "+i+" th row is : "+iSum);
            iSum = 0.0;
        }
    }

    public double MaximumAll()
    {
        double iMax = Arr[0][0].doubleValue();
        int i = 0;
        int j = 0;

        for(i = 0; i < iRow; i++)
        {
            for(j = 0; j < iCol; j++)
            {
                if(Arr[i][j].doubleValue() > iMax)
                {
                    iMax = Arr[i][j].doubleValue();
                }
            }
        }

        return iMax;
    }

    public double MinimumAll()
    {
        double iMin = Arr[0][0].doubleValue();
        int i= 0, j = 0;

        for(i = 0; i < iRow; i++)
        {
            for(j = 0; j < iCol; j++)
            {
                if(Arr[i][j].doubleValue() < iMin)
                {
                    iMin = Arr[i][j].doubleValue();
                }
            }
        }

        return iMin;
    }

    
}

class program429 
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        int iRow = 0;
        int iCol = 0;
        double iRet = 0;

        System.out.println("Enter number of rows :");
        iRow = sobj.nextInt();

        System.out.println("Enter number of columns :");
        iCol = sobj.nextInt();

        MatrixLB mobj = new MatrixLB(iRow, iCol);

        mobj.Accept();
        mobj.Display();

        iRet = mobj.SummationAll();
        System.out.println("Summation of all elements is : "+iRet);

        mobj.SummationRow();

        iRet = mobj.MaximumAll();
        System.out.println("Maximum elements is : "+iRet);

        iRet = mobj.MinimumAll();
        System.out.println("Minimum elements is : "+iRet);

        mobj = null;
        System.gc();

        
    }
}