class LoginSecurityManagementSystem{
static int maxAttempts;
static{
maxAttempts=3;
System.out.println("Security Policy Loaded");
}
String username;
String password;
int attempts=0;
boolean locked=false;
LoginSecurityManagementSystem(String username,String password){
this.username=username;
this.password=password;
}
static boolean canAttempt(LoginSecurityManagementSystem user){
return !user.locked&&user.attempts<maxAttempts;
}
void login(String enteredPassword){
if(!canAttempt(this)){
System.out.println(username+" Account is Locked");
return;
}
if(password.equals(enteredPassword)){
System.out.println(username+" Login Successful");
attempts=0;
}else{
attempts++;
System.out.println(username+" Incorrect Password");
if(attempts>=maxAttempts){
locked=true;
System.out.println(username+" Account Locked");
}
}
}
public static void main(String[] args){
LoginSecurityManagementSystem u1=new LoginSecurityManagementSystem("Arun","1234");
LoginSecurityManagementSystem u2=new LoginSecurityManagementSystem("Priya","5678");
LoginSecurityManagementSystem u3=new LoginSecurityManagementSystem("Kavin","9999");
u1.login("1234");
u2.login("0000");
u2.login("1111");
u2.login("2222");
u2.login("5678");
u3.login("0000");
System.out.println("Arun Eligible: "+canAttempt(u1));
System.out.println("Priya Eligible: "+canAttempt(u2));
System.out.println("Kavin Eligible: "+canAttempt(u3));
}
}