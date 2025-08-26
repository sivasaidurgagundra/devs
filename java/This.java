import java.io.*;
class This
{
int x,y:
void getxy(int x,int y)
this.x=x;
this.y=y;
}
public static void main(String arg[])
{
This obj=new Thissample();
obj.getxy(100,300);
System.out.println("x value="+obj.x);
System.out.println("y value="+obj.y);
}