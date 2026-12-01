class Student{
String USN;
String Name;
public void accept(String usn,String name){
this.USN=usn;
this.Name=name;
}
public void display(){
System.out.println("USN: "+USN+"|Name: "+Name);
}
}
public class Main{
public static void main(String[]args){
Student student1=new Student();
Student student2=new Student();
Student student3=new Student();
student1.accept("A01","Aditi");
student2.accept("A02","Amogh");
student3.accept("A03","Aishwarya");
System.out.println("Student Details");
student1.display();
student2.display();
student3.display();
}
}