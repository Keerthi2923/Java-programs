class ApplicationConfigurationManagement{
static String appName;
static String version;
static int maxSessions;
static{
appName="ParkMind AI";
version="1.0";
maxSessions=100;
System.out.println("Application Configuration Loaded");
}
static void display(){
System.out.println("Application Name: "+appName);
System.out.println("Version: "+version);
System.out.println("Maximum Sessions: "+maxSessions);
}
static boolean checkVersion(String v){
return version.equals(v);
}
public static void main(String[] args){
display();
System.out.println("Supports Version 1.0: "+checkVersion("1.0"));
System.out.println("Supports Version 2.0: "+checkVersion("2.0"));
}
}