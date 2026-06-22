import java.io.*;
import java.util.*;
class fav
{
  public static void main (String []args)
{
  System.out.println("enter your cricktername and shotname:");
  Scanner s=new Scanner(System.in);
  String cricktername=s.nextLine();
  String shotname=s.nextLine();
  if((cricktername.equals("dhoni") && shotname.equals("helicopter shot")) || (cricktername.equals("rohit") && shotname.equals("pull shot"))){
      System.out.println("fav shot");
}
else{
System.out.println("not my fav shot");
}
}
}

 
