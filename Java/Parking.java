interface parkingcharge
{
   public abstract int calculatecharge();
   public abstract void parkingdetails();
}

class vehicleparking
{
   String vehicleno, type;
   int phours;
   vehicleparking(String v, String t, int h)
   {
      vehicleno=v;
      type=t;
      phours=h;
   }
}

class twowheelers extends vehicleparking implements parkingcharge
{
   twowheelers(String v, int h)
   {
      super(v, "Two wheeler", h);
   }
   public int calculatecharge()
   {
      if(phours>2)
      {
         return(40+(phours-2)*10);
      }
      else
      {
         return(phours*20);
      }
   }
   public void parkingdetails()
   {
      System.out.println("Vehicle Number: "+vehicleno);
      System.out.println("Type: "+type);
      System.out.println("Parking Hours: "+phours);
      System.out.println("Parking Charge: Rs."+calculatecharge());
   }
}

class fourwheelers extends vehicleparking implements parkingcharge
{
   fourwheelers(String v, int h)
   {
      super(v, "Four wheeler", h);
   }
   public int calculatecharge()
   {
      if(phours>2)
      {
         return(100+(phours-2)*30);
      }
      else
      {
         return(phours*500);
      }
   }
   public void parkingdetails()
   {
      System.out.println("Vehicle Number: "+vehicleno);
      System.out.println("Type: "+type);
      System.out.println("Parking Hours: "+phours);
      System.out.println("Parking Charge: Rs."+calculatecharge());
   }
}

class Parking
{
   public static void main(String args[])
   {
      twowheelers bike= new twowheelers("KA52EA3777", 3);
      twowheelers scooter= new twowheelers("KA02AJ5678", 1);
      fourwheelers car= new fourwheelers("KA01HQ6813", 4);
      fourwheelers jeep= new fourwheelers("KA25JK1973", 3);
      bike.parkingdetails();
      scooter.parkingdetails();
      car.parkingdetails();
      jeep.parkingdetails();
   }
}