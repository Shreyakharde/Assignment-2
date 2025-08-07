public class Student16
{
int rollno;
String name;
int marks;
public Student16()
{
rollno=130;
name=Khushi;
marks=75;
System.out.println("RollNo:"+rollno"Name"+name"Marks:"+marks);
}
public Student16(int r)
{
rollno=r;
System.out.println("RollNo:"+rollno);
}
public Student16(int r,String n);
{
rollno=r;
name=n;
System.out.println("RollNo:"+rollno"Name:"+name);
}
public Student16(int r,String n,int m)
{
rollno=r;
name=n;
marks=m;
System.out.println("RollNo:"+rollno"Name:"+name"Marks:"+marks);
}
public static void main(String args[])
{
Student16 s1=new Student16();
Student16 s2=new Student16(136);
Student16 s3=new Student16(127,Shreya);
Student16 s4=new Student16(130,Khushi,80);
}
}