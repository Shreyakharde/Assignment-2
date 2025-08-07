//program to demonstrate inheritance and method overloading.//


class Parent
{
String surname="Kharde";
int balance=90000;
public void display()
{
System.out.println("Surname: "+surname+" Balance:"+balance);
}
}
public class Child extends Parent
{
public static void main(String args[ ])
{
Child ch=new Child();
ch.display();
}
}