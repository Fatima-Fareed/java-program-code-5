import java.util.Scanner;

public class Finalcateringcost{
	public static void main(String []args){
	
		int fixedservicefee = 1500;
	Scanner input = new Scanner(System.in);
	System.out.println("Enter number of guest");
	int guest = input.nextInt();
	System.out.println("Enter catering cost per guest: ");
	double costperguest = input.nextDouble();
	double discount = 0;
			if (costperguest<=0&&guest<=0){
return;
}
else {
	if(guest>20&&guest<49){
	discount = 5;
 }

	else if(guest>50&&guest<99){
	discount = 10;
}

	else if(guest>100&&guest<199){
	discount = 15;
}

	else if(guest>200){
	discount = 20; 
}

	else if(guest<20){
	discount = 0;
}

	else{System.out.println("invalid");
}
		double totalbeforediscount = costperguest*guest;
		double discountamount = discount/100;
		double afterdiscount = totalbeforediscount-discountamount;
		double finalamount = afterdiscount+fixedservicefee;
		System.out.println("Total Before Discount: Rs."+ totalbeforediscount);
		System.out.println("Discount Amount: "+ discountamount);
		System.out.println("Cost After Discount: Rs."+ afterdiscount);
		System.out.println("Service Fee: Rs."+ fixedservicefee);
		System.out.println("Final Amount Payable: Rs."+ finalamount);
}
}
	}
