class VehicleRentalManagementSystem{
static int count=0;
String registrationNumber;
String vehicleType;
VehicleRentalManagementSystem(String registrationNumber,String vehicleType){
this.registrationNumber=registrationNumber;
this.vehicleType=vehicleType;
count++;
}
void display(){
System.out.println("Registration Number: "+registrationNumber);
System.out.println("Vehicle Type: "+vehicleType);
}
static boolean compareCategory(VehicleRentalManagementSystem v1,VehicleRentalManagementSystem v2){
return v1.vehicleType.equalsIgnoreCase(v2.vehicleType);
}
static void displayCount(){
System.out.println("Total Vehicles: "+count);
}
public static void main(String[] args){
VehicleRentalManagementSystem v1=new VehicleRentalManagementSystem("TN45AB1234","Car");
VehicleRentalManagementSystem v2=new VehicleRentalManagementSystem("TN45CD5678","Bike");
VehicleRentalManagementSystem v3=new VehicleRentalManagementSystem("TN45EF9012","Car");
v1.display();
v2.display();
v3.display();
displayCount();
System.out.println("V1 and V2 Same Category: "+compareCategory(v1,v2));
System.out.println("V1 and V3 Same Category: "+compareCategory(v1,v3));
}
}