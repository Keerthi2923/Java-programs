class ElectricityBillingSystem{
static double pricePerUnit=5.50;
int consumerNumber;
double units;
ElectricityBillingSystem(int consumerNumber,double units){
this.consumerNumber=consumerNumber;
this.units=units;
}
static void changeRate(double rate){
pricePerUnit=rate;
}
static double calculateBill(double units){
return units*pricePerUnit;
}
void display(){
System.out.println("Consumer Number: "+consumerNumber);
System.out.println("Units Consumed: "+units);
System.out.println("Bill Amount: Rs."+calculateBill(units));
}
public static void main(String[] args){
ElectricityBillingSystem c1=new ElectricityBillingSystem(101,100);
ElectricityBillingSystem c2=new ElectricityBillingSystem(102,200);
System.out.println("Initial Rate: "+pricePerUnit);
c1.display();
c2.display();
changeRate(7.00);
System.out.println("Revised Rate: "+pricePerUnit);
c1.display();
c2.display();
System.out.println("Bill for 150 Units: Rs."+calculateBill(150));
}
}