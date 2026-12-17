class OnlineShoppingCartSystem{
static int totalProducts=0;
String customerName;
int cartCount=0;
OnlineShoppingCartSystem(String customerName){
this.customerName=customerName;
}
void addProducts(int count){
cartCount+=count;
totalProducts+=count;
}
void display(){
System.out.println("Customer: "+customerName);
System.out.println("Cart Products: "+cartCount);
}
static void displayTotal(){
System.out.println("Total Products: "+totalProducts);
}
public static void main(String[] args){
OnlineShoppingCartSystem c1=new OnlineShoppingCartSystem("Arun");
OnlineShoppingCartSystem c2=new OnlineShoppingCartSystem("Priya");
OnlineShoppingCartSystem c3=new OnlineShoppingCartSystem("Kavin");
c1.addProducts(3);
c2.addProducts(5);
c3.addProducts(2);
c1.display();
c2.display();
c3.display();
displayTotal();
}
}