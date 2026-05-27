interface Shape{
    double area(double x);
}
class Circle implements Shape{
    @Override
    public double area(double radius){
        return Math.PI*radius*radius;
    }
}
class Square implements Shape{
    @Override
    public double area(double side){
        return side*side;
    }
}
public class ShapeDemo {
    public static void main(String[] args){
        Shape square=new Square();
        Shape circle=new Circle();
        System.out.println(square.area(3));
        System.out.println("---");
        System.out.println(circle.area(3));
    }
}
