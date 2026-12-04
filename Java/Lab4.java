abstract class EnergySource
{
   int source_id;
   double energy_gen;
   String source_name;
   abstract double efficiency();
   void display()
   {
      System.out.println("Source ID: "+source_id);
      System.out.println("Source Name: "+source_name);
      System.out.println("Engergy Generated: "+energy_gen+" kW");
      System.out.println("Efficiency: "+efficiency());
   }
}

class Solar extends EnergySource
{
   Solar(int id, String name, double gen)
   {
      source_id=id;
      source_name=name;
      energy_gen=gen;
   }
   double efficiency()
   {
      return energy_gen/50;
   }
}

class Wind extends EnergySource
{
   Wind(int id, String name, double gen)
   {
      source_id=id;
      source_name=name;
      energy_gen=gen;
   }
   double efficiency()
   {
      return energy_gen/80;
   }
}

class Lab4
{
   public static void main(String args[])
   {
      Solar s1= new Solar(101,"s1",567890.1);
      Wind w1= new Wind(201,"w1",789110.2);
      s1.display();
      w1.display();
   }
}