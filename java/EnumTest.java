enum Car{
Kia,
Nano,
Maruti,
}
class EnumTest {
public static void main(String args[]){
Car c;
c=Car.Nano;
System.out.println("value of c:" + c);
switch(c){
case Maruti:
System.out.println("maruti car");
break;
case Kia:
System.out.println("kia car");
break;
}
}
} 