package ArraysTest;

import java.util.Scanner;

public class WeekDaysOfArrays {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the position:");
	int position=sc.nextInt();
String[] day={"Sunday","Monday","tuesday","wednesday","thrusday","friday","saturday"};

if(position >= 0 && position<=6) {
	System.out.println("valide");
	System.out.println(day[position]);

}
else {
	System.out.println("not valide");
}
sc.close();
	}	
}