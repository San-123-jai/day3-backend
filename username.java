import java.io.*;
import java.util.*;
class username
{
public static void main (String[] args)
{
System.out.println("enter username and pass");
Scanner s=new Scanner(System.in);
String username=s.next();
String pass=s.next();
	
	if( (username.equals("sanjai")) && (pass.equals("san@556")) || (username.equals("joe")) && (pass.equals("joe@556")) ){
		System.out.println("valid user");
	}
	else
	{
		System.out.println("invalid user");
	}
}
}