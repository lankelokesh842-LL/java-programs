class person
{
void introduce()
{
System.out.println("I AM A PERSON");
}
}
class Student extends person
{
void study()
{
System.out.println("I AM STUDYING");
}
}
class CollegeStudent extends Student
{
void attendLecture()
{
System.out.println("I AM ATTENDING A LECTURES IN SRGEC");
}
}
public class MultilevelInheritencePerson
{
public static void main(String[] args)
{
CollegeStudent cs=new CollegeStudent();
cs.introduce();
cs.study();
cs.attendLecture();
}
}