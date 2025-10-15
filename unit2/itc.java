
import java.util.*;
class itc
{
static String name;
static int rollnum;
void details()
{
System.out.println("rollnum:"+rollnum);
}
void display()
{
System.out.println("name:"+name);
}
public static void main(String[] args)
{
itc obj=new itc();
obj.name="lokesh";
obj.rollnum=9;
obj.details();
obj.display();
}
}















































