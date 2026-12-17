class EmployeePayrollManagement{
static int nextId=1001;
static int count=0;
int employeeId;
String name;
double salary;
EmployeePayrollManagement(String name,double salary){
this.employeeId=nextId++;
this.name=name;
this.salary=salary;
count++;
}
void display(){
System.out.println("Employee ID: "+employeeId);
System.out.println("Name: "+name);
System.out.println("Salary: "+salary);
}
static void displayCount(){
System.out.println("Total Employees: "+count);
}
public static void main(String[] args){
EmployeePayrollManagement e1=new EmployeePayrollManagement("Arun",25000);
EmployeePayrollManagement e2=new EmployeePayrollManagement("Priya",30000);
EmployeePayrollManagement e3=new EmployeePayrollManagement("Kavin",28000);
EmployeePayrollManagement e4=new EmployeePayrollManagement("Divya",35000);
EmployeePayrollManagement e5=new EmployeePayrollManagement("Rahul",32000);
e1.display();
e2.display();
e3.display();
e4.display();
e5.display();
displayCount();
}
}