class person 
{
void inheritence()
{
System.out.println("i am a person.");
}
}
class studentextendsperson
{
void study()
{
System.out.println("i am studying.");
}
}
public class singleinheritenceperson
{
public static void main(String[] args)
{
Student s=new Student();
s.introduce();
s.study();
}
}