// Write a Java program to input electricity unit charges and calculate total electricity bill according to the given condition:
    // For first 50 units Rs. 0.50/unit
    // For next 100 units Rs. 0.75/unit
    // For next 100 units Rs. 1.20/unit
    // For unit above 250 Rs. 1.50/unit
    // An additional surcharge of 20% is added to the bill

import java.util.Scanner;

class ElectricityBill{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the units: ");
		int unit= sc.nextInt();

		if(unit<=50){
			double bill=unit*0.50;
			double surcharge = bill*20/100;
			double totalBill = bill+surcharge;
			System.out.println("Total Units             : "+unit);
			System.out.println("Bill                    : "+bill);
			System.out.println("Surcharge               : "+surcharge);
			System.out.println("Your electricity bill is: "+totalBill);
		}
		else if(unit>50 && unit<=150){
			double bill1=unit*0.75;
			double surcharge = bill1*20/100;
			double totalBill1 = bill1+surcharge;
			System.out.println("Total Units             : "+unit);
			System.out.println("Bill                    : "+bill1);
			System.out.println("Surcharge               : "+surcharge);
			System.out.println("Your electricity bill is: "+totalBill1);
		}
		else if(unit>150 && unit<=250){
			double bill2=unit*1.20;
			double surcharge = bill2*20/100;
			double totalBill2 = bill2+surcharge;
			System.out.println("Total Units             : "+unit);
			System.out.println("Bill                    : "+bill2);
			System.out.println("Surcharge               : "+surcharge);
			System.out.println("Your electricity bill is: "+totalBill2);
		}
		else{
			double bill3=unit*1.50;
			double surcharge = bill3*20/100;
			double totalBill3 = bill3+surcharge;
			System.out.println("Total Units             : "+unit);
			System.out.println("Bill                    : "+bill3);
			System.out.println("Surcharge               : "+surcharge);
			System.out.println("Your electricity bill is: "+totalBill3);
		}
	}
}