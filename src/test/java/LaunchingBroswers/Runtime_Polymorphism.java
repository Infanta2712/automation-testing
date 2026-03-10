package LaunchingBroswers;
import java.util.Scanner;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Runtime_Polymorphism {
	public static void main(String[]args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter browser name");

	String name = sc.next();
	if(name.equalsIgnoreCase("chrome")) {
		new ChromeDriver();
	}
	else if(name.equalsIgnoreCase("edge")) {
		new EdgeDriver();
	}
	else {
		System.out.println("enter valid browser name:");
	}
	

}
}
