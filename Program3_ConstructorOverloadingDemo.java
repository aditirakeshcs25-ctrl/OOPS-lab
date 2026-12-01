class Box {
double width, height, depth;
Box(){
width=1.0;
height=1.0;
depth=1.0;
}
Box(double side) {
width=side;
height=side;
depth=side;
}
Box(double w,double h,double d) {
width=w;
height=h;
depth=d;
}
double getVolume() {
return width*height*depth;
}
}
public class Program3_ConstructorOverloadingDemo {
public static void main(String[] args) {
Box b1=new Box();
Box b2= new Box(2);
Box b3= new Box(1,2,3);
System.out.println("Volume 1: "+b1.getVolume());
System.out.println("Volume 2: "+b2.getVolume());
System.out.println("Volume 3: "+b3.getVolume());
}
}