class Rectangle{
double length;
double width;
void setDimensions(double l,double w){
length =l;
width=w;
}
double calculateArea(){
return length*width;
}
void displayDetails(){
System.out.println("Length: "+length+",Width: "+width);
System.out.println("Area: "+calculateArea());
}
}
public class Program1_ClassObjectDemo{
public static void main(String[]args){
Rectangle rect1= new Rectangle();
rect1.setDimensions(10,50);
Rectangle rect2=new Rectangle();
rect2.setDimensions(9,25);
System.out.println("Rectangle 1 Details");
rect1.displayDetails();
System.out.println("Rectangle 2 Details");
rect2.displayDetails();
}
}