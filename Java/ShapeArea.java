abstract class Shape
{
   abstract void calculateArea();
}

class Circle extends Shape
{
   int r;
   Circle(int rad)
   {
      r= rad;
   }
   void calculateArea()
   {
      double area=3.14*r*r;
      System.out.println("Area= "+area);
   }
}

class Rectangle extends Shape
{
   int l,b;
   Rectangle(int len, int br)
   {
      l=len;
      b=br;
   }
   void calculateArea()
   {
      float area= l*b;
      System.out.println("Area= "+area);
   }
}

class ShapeArea
{
   public static void main(String args[])
   {
      Circle c= new Circle(5);
      Rectangle r= new Rectangle(10, 20);
      c.calculateArea();
      r.calculateArea();
   }
}