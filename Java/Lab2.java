class Book
{
   int book_id, price;
   String title, author;
   static int totalbook=0;
   Book(int id, String btit, String aut, int p)
   {
      book_id=id;
      title=btit;
      author= aut;
      price= p;
      totalbook++;
   }
   void display()
   {
      System.out.println("Book ID: "+book_id);
      System.out.println("Title: "+title);
      System.out.println("Price: "+price);
      System.out.println("Author: "+author);
   }
   void search(int bid)
   {
      if(book_id==bid)
      {
         System.out.println("Book found");
      }
      else
      {
         System.out.println("Book not found");
      }
   }
   void search(int bid, String titl)
   {
      if(book_id==bid&& title.equalsIgnoreCase(titl))
      {
         System.out.println("Book found");
      }
      else
      {
         System.out.println("Book not found");
      }
   }
   Book findcostlier(Book b)
   {
      if(this.price>b.price)
      {
         return this;
      }
      else
      {
         return b;
      }
   }
}

class Lab2
{
   public static void main()
   {
      Book b1= new Book(100,"Abc","Xyz",500);
      Book b2= new Book(101,"Ade","Wxz",600);
      Book b3= new Book(102,"Ghi","Pqr",660);
      b1.search(501);
      b1.search(100,"abc");
      b1.findcostlier(b2);
      System.out.println(Book.totalbook);
   }
}    