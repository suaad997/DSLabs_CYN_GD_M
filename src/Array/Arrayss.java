package Array;

import java.util.Scanner;

public class Arrayss {
    Scanner input=new Scanner(System.in);

   public void traversal(int []a){
       for(int i=0; i<a.length; i++)
           System.out.println("Index["+i+"]="+a[i]);

   }
    public void traversal2(int []a){
        for(int e:a)
            System.out.println(e);

    }

    public void insert(int []a){
        System.out.println("enter "+a.length+" elements");
        for(int i=0; i<a.length; i++)
            a[i]=input.nextInt();

    }





}
