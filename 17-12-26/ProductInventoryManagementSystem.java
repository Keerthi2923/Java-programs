class ProductInventoryManagementSystem{
static double taxPercentage;
int productId;
String name;
double price;
static{
taxPercentage=18.0;
System.out.println("Inventory Management System Loaded");
}
ProductInventoryManagementSystem(int productId,String name,double price){
this.productId=productId;
this.name=name;
this.price=price;
}
static void changeTax(double tax){
taxPercentage=tax;
}
static double calculateFinalPrice(double price){
return price+(price*taxPercentage/100);
}
void display(){
System.out.println("Product ID: "+productId);
System.out.println("Product Name: "+name);
System.out.println("Price: "+price);
System.out.println("Final Price: "+calculateFinalPrice(price));
}
public static void main(String[] args){
ProductInventoryManagementSystem p1=new ProductInventoryManagementSystem(101,"Laptop",50000);
ProductInventoryManagementSystem p2=new ProductInventoryManagementSystem(102,"Mobile",20000);
ProductInventoryManagementSystem p3=new ProductInventoryManagementSystem(103,"Tablet",15000);
System.out.println("Initial Tax: "+taxPercentage+"%");
p1.display();
p2.display();
p3.display();
changeTax(12.0);
System.out.println("Revised Tax: "+taxPercentage+"%");
p1.display();
p2.display();
p3.display();
System.out.println("Final Price: "+calculateFinalPrice(10000));
}
}