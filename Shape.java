abstract class Shape {
  abstract double area();

  public static void main(String[] args){
    Circle circle = new Circle(5);
    Rectangle rectangle = new Rectangle(4, 6);
    Triangle triangle = new Triangle(3, 7);

    System.out.println("Area of Circle: " + circle.area());
    System.out.println("Area of Rectangle: "  + rectangle.area());
    System.out.println("Area of Triangle: " + triangle.area());
  }

}
class Circle extends Shape{
  double radius;

  Circle(double radius){
    this.radius=radius;
  }
  double area(){
    return Math.PI*radius*radius;
  }
}
class Rectangle extends Shape{
  double length;
  double breadth; 
  
  Rectangle(double length,double breadth){
    this.length=length;
    this.breadth=breadth;   
  }

  double area(){
    return length*breadth;
  }

}
class Triangle extends Shape{
  double base;
  double height;

  Triangle(double base,double height){
    this.base=base;
    this.height=height;
  }
  double area(){
    return 0.5*base*height;
  }

}
 

