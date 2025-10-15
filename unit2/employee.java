class employee {
string name;
double salary;
void details()
{
System.out.println("name:"+name);
System.out.println("salary:"+salary);
}
}
public class main program {

public static void main(String  args[])
{
employee patlu=new employee();
employee motu=new employee();
patlu.name="john";
patlu.salary=10000;
employee.patlu=motu;
patlu.details();
motu.details();
}
}