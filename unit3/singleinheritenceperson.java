class person 
{
void introduce()
{
System.out.println("i am a person.");
}
}
class Student extends person
{
void study()
{
System.out.println("i am studying.");
}
}
public class SingleInheritencePerson
{
public static void main(String[] args)
{
Student s=new Student();
s.introduce();
s.study();
}
}