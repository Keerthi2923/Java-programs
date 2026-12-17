class UniversityStudentRegistrationSystem{
static int count=0;
int id;
String name;
UniversityStudentRegistrationSystem(int id,String name){
this.id=id;
this.name=name;
count++;
}
void display(){
System.out.println("Student ID: "+id);
System.out.println("Name: "+name);
}
static void displayCount(){
System.out.println("Total Registrations: "+count);
}
public static void main(String[] args){
UniversityStudentRegistrationSystem s1=new UniversityStudentRegistrationSystem(101,"Arun");
UniversityStudentRegistrationSystem s2=new UniversityStudentRegistrationSystem(102,"Priya");
UniversityStudentRegistrationSystem s3=new UniversityStudentRegistrationSystem(103,"Kavin");
UniversityStudentRegistrationSystem s4=new UniversityStudentRegistrationSystem(104,"Divya");
s1.display();
s2.display();
s3.display();
s4.display();
displayCount();
}
}