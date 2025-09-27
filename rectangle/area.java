
package rectangle;

public class area
{
 int x,y;
   int ar=0;
   public void accept(int l, int b)
   {
	  x=l;
	  y=b;
	ar=x*y;
	}
	public void display()
	{
		System.out.println("\n Area of rectangle="+ar);
	}

}
