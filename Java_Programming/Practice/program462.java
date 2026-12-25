// Arraylist (Basics for study tracker project)

import java.util.*;

class program462
{
    public static void main(String A[])
    {
        ArrayList <Integer> aobj = new ArrayList <Integer> ();

        aobj.add(11);
        aobj.add(21);
        aobj.add(51);
        aobj.add(101);
        aobj.add(51);

        // for each loop

        for(int no : aobj)
        {
            System.out.println(no);
        }
        
    }
}